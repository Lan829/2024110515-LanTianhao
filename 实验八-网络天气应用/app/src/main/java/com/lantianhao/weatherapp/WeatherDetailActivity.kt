package com.lantianhao.weatherapp

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.lantianhao.weatherapp.model.WeatherResponse
import org.json.JSONObject
import java.util.Locale

class WeatherDetailActivity : AppCompatActivity() {

    private lateinit var tvCity: TextView
    private lateinit var tvUpdateTime: TextView
    private lateinit var tvWendu: TextView
    private lateinit var tvWeatherType: TextView
    private lateinit var tvShidu: TextView
    private lateinit var tvPm25: TextView
    private lateinit var tvQuality: TextView
    private lateinit var tvGanmao: TextView
    private lateinit var ivWeather: ImageView
    private lateinit var forecastContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather_detail)

        tvCity = findViewById(R.id.tvCity)
        tvUpdateTime = findViewById(R.id.tvUpdateTime)
        tvWendu = findViewById(R.id.tvWendu)
        tvWeatherType = findViewById(R.id.tvWeatherType)
        tvShidu = findViewById(R.id.tvShidu)
        tvPm25 = findViewById(R.id.tvPm25)
        tvQuality = findViewById(R.id.tvQuality)
        tvGanmao = findViewById(R.id.tvGanmao)
        ivWeather = findViewById(R.id.ivWeather)
        forecastContainer = findViewById(R.id.forecastContainer)

        findViewById<android.view.View>(R.id.buttonBack).setOnClickListener { finish() }

        val cityCode = intent.getStringExtra(EXTRA_CITY_CODE) ?: "101010100"
        val cityName = intent.getStringExtra(EXTRA_CITY_NAME) ?: "北京"
        tvCity.text = cityName

        loadWeather(cityCode)
    }

    /**
     * 使用 Volley 异步请求天气接口。
     */
    private fun loadWeather(cityCode: String) {
        val url = "http://t.weather.itboy.net/api/weather/city/$cityCode"
        val queue = Volley.newRequestQueue(this)
        val request = JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response -> handleWeather(response) },
            { error ->
                Toast.makeText(
                    this,
                    getString(R.string.toast_weather_failed, error.message ?: ""),
                    Toast.LENGTH_LONG
                ).show()
            }
        )
        queue.add(request)
    }

    private fun handleWeather(json: JSONObject) {
        val weather: WeatherResponse = try {
            Gson().fromJson(json.toString(), WeatherResponse::class.java)
        } catch (e: Exception) {
            Toast.makeText(
                this,
                getString(R.string.toast_weather_failed, e.message ?: ""),
                Toast.LENGTH_LONG
            ).show()
            return
        }

        tvUpdateTime.text = getString(R.string.label_update_time, weather.cityInfo.updateTime)
        tvWendu.text = getString(R.string.label_temperature, weather.data.wendu)
        tvShidu.text = getString(R.string.label_humidity, weather.data.shidu)
        tvPm25.text = getString(R.string.label_pm25, formatPm25(weather.data.pm25))
        tvQuality.text = getString(R.string.label_quality, weather.data.quality)
        tvGanmao.text = getString(R.string.label_ganmao, weather.data.ganmao)

        val today = weather.data.forecast.firstOrNull()
        if (today != null) {
            tvWeatherType.text = today.type
            ivWeather.setImageResource(getWeatherIcon(today.type))
        }

        showForecast(weather)
    }

    private fun formatPm25(pm25: Double?): String {
        if (pm25 == null) {
            return getString(R.string.placeholder_dash)
        }
        return if (pm25 % 1.0 == 0.0) {
            pm25.toInt().toString()
        } else {
            String.format(Locale.getDefault(), "%.1f", pm25)
        }
    }

    /**
     * 根据天气类型返回对应的图标资源。
     */
    private fun getWeatherIcon(type: String): Int {
        return when {
            type.contains("晴") -> R.drawable.sun
            type.contains("多云") -> R.drawable.mcloud
            type.contains("阴") -> R.drawable.cloud
            type.contains("雷") -> R.drawable.thunder
            type.contains("雨") -> R.drawable.rain
            type.contains("雪") -> R.drawable.snow
            else -> R.drawable.sun
        }
    }

    /**
     * 动态展示未来几天的天气预报。
     */
    private fun showForecast(weather: WeatherResponse) {
        forecastContainer.removeAllViews()
        val forecasts = weather.data.forecast.take(6)
        val inflater = LayoutInflater.from(this)
        for (f in forecasts) {
            val item = inflater.inflate(R.layout.item_forecast, forecastContainer, false)
            item.findViewById<TextView>(R.id.tvForecastDate).text =
                getString(R.string.label_forecast_date, f.week, f.ymd)
            item.findViewById<TextView>(R.id.tvForecastType).text = f.type
            item.findViewById<TextView>(R.id.tvForecastTemp).text =
                getString(R.string.label_forecast_temp, f.low, f.high)
            item.findViewById<TextView>(R.id.tvForecastWind).text =
                getString(R.string.label_forecast_wind, f.fx, f.fl)
            item.findViewById<ImageView>(R.id.ivForecast).setImageResource(getWeatherIcon(f.type))
            forecastContainer.addView(item)
        }
    }

    companion object {
        const val EXTRA_CITY_CODE = "city_code"
        const val EXTRA_CITY_NAME = "city_name"
    }
}
