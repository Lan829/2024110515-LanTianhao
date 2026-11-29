# 实验八：网络天气应用（NetworkWeatherApp）

Android 移动应用开发 实验八：使用 Volley 请求天气接口、Gson 解析 JSON，实现城市列表 + 天气详情展示。
应用标题（姓名+学号）：**兰天浩2024110515**。

## 一、实验要求对照

| 要求 | 实现 |
| --- | --- |
| 采用多线程读取本地城市列表 JSON，Gson 解析 | `MainActivity` 开启子线程读取 `res/raw/citycode.json`，用 `Gson().fromJson(...)` 解析为 `List<City>` |
| 主界面访问并显示城市列表 | `ListView` + `CityAdapter` 展示所有含 `city_code` 的城市 |
| 选择城市后在第二界面显示天气详情 | 点击城市跳转 `WeatherDetailActivity`，用 Volley 请求 `http://t.weather.itboy.net/api/weather/city/{code}`，展示温度/湿度/空气质量/未来预报，并根据天气类型显示对应图标 |
| APP 标题改为“姓名+学号” | `app_name` = 兰天浩2024110515 |

## 二、环境

| 项目 | 版本 |
| --- | --- |
| Android Studio | Flamingo 及以上（AGP 7.4.2） |
| Gradle | 7.6（已带 wrapper） |
| JDK | 17 |
| 编译 / 目标 SDK | Android 13 / API 33 |
| 最低运行版本 | Android 7.0 / API 24 |
| 主要依赖 | Volley 1.2.1、Gson 2.10.1、AppCompat 1.6.1、Material 1.9.0 |

## 三、运行步骤

1. 用 Android Studio 打开本目录，等待 Gradle 同步（如需加速已配置阿里云镜像仓库）。
2. 连接真机或启动模拟器（模拟器无法上网时，可用 `emulator -avd Pixel_2_API_29 -dns-server 8.8.8.8,114.114.114.114` 启动）。
3. 运行应用，主界面显示城市列表，点击任意城市进入天气详情页。
4. 天气数据来自接口 `http://t.weather.itboy.net/api/weather/city/{city_code}`，需联网。

## 四、工程结构

```
app/src/main/java/com/lantianhao/weatherapp/
├── MainActivity              // 多线程读取本地城市列表 + Gson 解析 + ListView 展示
├── WeatherDetailActivity     // Volley 请求天气接口 + 详情展示 + 未来预报
├── adapter/CityAdapter       // 城市列表适配器
└── model/
    ├── City                  // 城市实体（对应 citycode.json）
    └── WeatherResponse       // 天气返回实体（WeatherResponse/CityInfo/WeatherData/Forecast/Yesterday）
app/src/main/res/
├── layout/                   activity_main、activity_weather_detail、item_city、item_forecast
├── drawable/                 sun/mcloud/cloud/rain/snow/thunder 天气图标 + ic_launcher
├── raw/citycode.json         本地城市列表（来自课程附件）
└── values/                   strings、colors、themes
docs/                         实验报告
```

## 五、关键实现

- **多线程读取本地 JSON**：`Thread { ... }.start()` 子线程中读取 `res/raw/citycode.json`（使用 UTF-8 编码避免中文乱码），解析完成后通过 `runOnUiThread` 更新列表。
- **Gson 解析城市列表**：`Gson().fromJson(json, object : TypeToken<List<City>>() {}.type)`，并过滤出 `city_code` 非空的具体城市。
- **Volley 请求天气**：`Volley.newRequestQueue(this)` + `JsonObjectRequest`，异步回调中解析天气数据并刷新界面。
- **天气图标映射**：根据 `forecast.type`（晴/多云/阴/雨/雪/雷）返回对应 drawable 图标。
- **明文网络**：接口为 `http://`，`AndroidManifest.xml` 中开启 `android:usesCleartextTraffic="true"`。

## 六、实验报告

`docs/实验八_网络天气应用_2024110515_兰天浩.docx`

## 七、仓库地址

https://github.com/Lan829/2024110515-LanTianhao
