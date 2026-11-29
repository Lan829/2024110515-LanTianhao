package com.lantianhao.weatherapp

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.lantianhao.weatherapp.adapter.CityAdapter
import com.lantianhao.weatherapp.model.City
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private val cities = mutableListOf<City>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        listView = findViewById(R.id.listView)

        loadCityList()
    }

    /**
     * 多线程读取本地城市列表 JSON 文件，并使用 Gson 进行解析。
     */
    private fun loadCityList() {
        Thread {
            val json = readFileFromRaw(R.raw.citycode)
            val type = object : TypeToken<List<City>>() {}.type
            val cityList: List<City> = Gson().fromJson(json, type)
            // 只保留包含城市编码的具体城市（省份等条目的 city_code 为空）
            val filtered = cityList.filter { it.cityCode.isNotEmpty() }

            if (isFinishing || isDestroyed) {
                return@Thread
            }
            runOnUiThread {
                cities.clear()
                cities.addAll(filtered)
                val adapter = CityAdapter(this, cities)
                listView.adapter = adapter
                listView.setOnItemClickListener { _, _, position, _ ->
                    val city = cities[position]
                    val intent = Intent(this, WeatherDetailActivity::class.java)
                    intent.putExtra(WeatherDetailActivity.EXTRA_CITY_CODE, city.cityCode)
                    intent.putExtra(WeatherDetailActivity.EXTRA_CITY_NAME, city.cityName)
                    startActivity(intent)
                }
                Toast.makeText(
                    this,
                    getString(R.string.toast_city_loaded, filtered.size),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }.start()
    }

    /**
     * 从 res/raw 读取文件内容，使用 UTF-8 编码避免中文乱码。
     */
    private fun readFileFromRaw(rawName: Int): String {
        val inputReader = InputStreamReader(resources.openRawResource(rawName), Charsets.UTF_8)
        val bufReader = BufferedReader(inputReader)
        val sb = StringBuilder()
        var line: String? = bufReader.readLine()
        while (line != null) {
            sb.append(line)
            line = bufReader.readLine()
        }
        bufReader.close()
        return sb.toString()
    }
}
