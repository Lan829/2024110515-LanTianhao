package com.lantianhao.weatherapp.model

import com.google.gson.annotations.SerializedName

/**
 * 天气接口返回结果，对应天气 API 的 JSON 结构。
 */
data class WeatherResponse(
    val message: String,
    val status: Int,
    val date: String,
    val time: String,
    @SerializedName("cityInfo")
    val cityInfo: CityInfo,
    val data: WeatherData
)

data class CityInfo(
    val city: String,
    val citykey: String,
    val parent: String,
    val updateTime: String
)

data class WeatherData(
    val shidu: String,
    val pm25: Double?,
    val pm10: Double?,
    val quality: String,
    val wendu: String,
    val ganmao: String,
    val forecast: List<Forecast>,
    val yesterday: Yesterday
)

data class Forecast(
    val date: String,
    val high: String,
    val low: String,
    val ymd: String,
    val week: String,
    val sunrise: String,
    val sunset: String,
    val aqi: Int?,
    val fx: String,
    val fl: String,
    val type: String,
    val notice: String
)

data class Yesterday(
    val date: String,
    val high: String,
    val low: String,
    val ymd: String,
    val week: String,
    val sunrise: String,
    val sunset: String,
    val aqi: Int?,
    val fx: String,
    val fl: String,
    val type: String,
    val notice: String
)
