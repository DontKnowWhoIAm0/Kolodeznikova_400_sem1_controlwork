package ru.kpfu.itis.Kolodeznikova.fx.chat.service;

import org.json.JSONObject;
import ru.kpfu.itis.Kolodeznikova.fx.chat.util.ApiConfig;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class WeatherService {

    public String getWeather(String city) {
        try {
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String urlStr = "https://api.openweathermap.org/data/2.5/weather?q="
                    + encodedCity + "&appid=" + ApiConfig.WEATHER_API_KEY + "&units=metric&lang=ru";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

            String response = reader.readLine();

            JSONObject json = new JSONObject(response);

            double temp = json.getJSONObject("main").getDouble("temp");
            String description = json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("description");

            return "Погода в городе " + city.substring(0, 1).toUpperCase() + city.substring(1) + ": " + temp + "°C, " + description + "\n";
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Не удалось найти город " + city.substring(0, 1).toUpperCase() + city.substring(1) + "\n";
        }
    }

}
