package com.lantianhao.weatherapp.model

import com.google.gson.annotations.SerializedName

/**
 * 城市信息实体，对应本地 citycode.json 中的一条记录。
 */
data class City(
    val id: Int,
    val pid: Int,
    @SerializedName("city_code")
    val cityCode: String,
    @SerializedName("city_name")
    val cityName: String,
    @SerializedName("post_code")
    val postCode: String?,
    @SerializedName("area_code")
    val areaCode: String?,
    val ctime: String?
)
