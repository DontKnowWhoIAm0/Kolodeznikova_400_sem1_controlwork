package ru.kpfu.itis.Kolodeznikova.fx.chat.service;

import org.json.JSONObject;
import ru.kpfu.itis.Kolodeznikova.fx.chat.util.ApiConfig;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ExchangeService {

    public String getRate(String currency) {
        try {
            currency = currency.toUpperCase();

            String urlStr = "https://openexchangerates.org/api/latest.json?app_id=" + ApiConfig.EXCHANGE_API_KEY + "&symbols=" + currency + ",RUB";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(sb.toString());

            if (!json.has("rates") || !json.getJSONObject("rates").has(currency)) {
                return "Не удалось найти валюту с кодом " + currency + "\n";
            }

            double currencyRate = json.getJSONObject("rates").getDouble(currency);
            double rubRate = json.getJSONObject("rates").getDouble("RUB");

            double rateToRub = rubRate / currencyRate;

            return "Курс " + currency + " к RUB: " + rateToRub + "\n";

        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return "Не удалось найти валюту с кодом " + currency + "\n";
        }
    }

}
