package ru.kpfu.itis.Kolodeznikova.fx.chat.util;

import java.io.InputStream;
import java.util.Properties;

public class ApiConfig {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = ApiConfig.class.getResourceAsStream("/application.properties")) {
            props.load(in);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final String WEATHER_API_KEY = props.getProperty("weather.api.key");
    public static final String EXCHANGE_API_KEY = props.getProperty("exchange.api.key");

}
