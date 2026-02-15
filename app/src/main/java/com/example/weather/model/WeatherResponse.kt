package com.example.weather.model

import com.google.gson.annotations.SerializedName

// 📁 data/model/WeatherResponse.kt
// Nämä data-luokat vastaavat API:n JSON-vastausta.
// Gson-kirjasto osaa automaattisesti muuntaa JSON:n näiksi luokiksi.

/*Esimerkki OpeanweatherApin JSON-vastauksesta:
    {"coord":{"lon":25.4682,"lat":65.0124},
    "weather":[{"id":803,"main":"Clouds","description":"broken clouds",
    "icon":"04d"}],"base":"stations",
    "main":{"temp":-18.27,"feels_like":-22.69,"temp_min":-18.27,
    "temp_max":-17.94,"pressure":1000,"humidity":78,"sea_level":1000,
    "grnd_level":998},"visibility":10000,"wind":{"speed":1.54,"deg":300},
    "clouds":{"all":75},"dt":1770900549,"sys":{"type":2,"id":74570,
    "country":"FI","sunrise":1770877778,"sunset":1770906916},
    "timezone":7200,"id":643492,"name":"Oulu","cod":200}
    */

data class WeatherResponse(
    val weather: List<Weather>,   // Lista säätiloista (yleensä 1 elementti)
    val main: Main,               // Lämpötila, kosteus, paine
    val wind: Wind,               // Tuulitiedot
    val name: String,             // Kaupungin nimi
    val sys: Sys                  // Maan koodi, auringonnousu/-lasku
)

data class Weather(
    val id: Int,                  // Sään ID-koodi
    val main: String,             // Pääkategoria: "Clouds", "Rain"
    val description: String,      // Tarkempi kuvaus: "pilvistä"
    val icon: String              // Kuvakkeen koodi: "04d"
)

data class Main(
    val temp: Double,             // Nykyinen lämpötila (°C kun units=metric)
    val feels_like: Double,       // Tuntuu kuin -lämpötila
    @SerializedName("temp_min")   // JSON: "temp_min" → Kotlin: tempMin
    val tempMin: Double,
    @SerializedName("temp_max")
    val tempMax: Double,
    val pressure: Int,            // Ilmanpaine (hPa)
    val humidity: Int             // Kosteus (%)
)

data class Wind(
    val speed: Double,            // Tuulen nopeus (m/s)
    val deg: Int                  // Tuulen suunta (asteet)
)

data class Sys(
    val country: String,          // Maakoodi: "FI"
    val sunrise: Long,            // Auringonnousu (Unix timestamp)
    val sunset: Long              // Auringonlasku (Unix timestamp)
)