Mitä retrofit tekee: Retro fit tekee HTTP pyyntöjen tekemisestä helppoa ja tyyppiturvallista. Retrofit tekee verkkopyynnöt ja muuntaa JSON-vastaukset kotlin oliksi.

Miten JSON muutetaan dataluokiksi: Retrofit käyttää Gson kirjastoa JSON:n automaattiseen jäsentämiseen. Esimerkiksi {"id": 1, "name": "John Doe"} on kotlin data luokkana data class User(val id: Int, val name: String).

Miten coroutines toimii tässä: ViewModelista löytyy esimerkiksi  viewModelScope.launch { _weatherState.value = Result.Loading, _weatherState.value = repository.getWeather(city)}, joka käynnistää coroutinen taustasäikeessä.
Taustasäikeessä tehdään API-kutsu ja se annetaan sitten UI komponentille. WeatherScreen kuuntelee tilan vaihdosta val weatherState by viewModel.weatherState.collectAsState() koodilla ja päivittää UI:n sen muuttuessa. 

Miten UI-tila toimii: ViewModel hallitsee WeatherState oliota. Kun tämän tila muuttuu, ViewModel jakaa UI:lle vain luettavan version. UI kuuntelee tämän muutosta ja päivittää muutosten tullessa. 

Miten API-key on tallennettu: Avain on tallennettu local.properties tiedostoon, josta se tuodaan koodiin BuildConfig-vakion kautta. Koodissa BuildConfig.OPENWEATHER_API_KEY antaa avaimen. 
