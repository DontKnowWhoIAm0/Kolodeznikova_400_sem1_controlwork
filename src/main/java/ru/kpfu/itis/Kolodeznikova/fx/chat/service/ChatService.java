package ru.kpfu.itis.Kolodeznikova.fx.chat.service;

public class ChatService {

    private final WeatherService weatherService = new WeatherService();
    private final ExchangeService exchangeService = new ExchangeService();

    public boolean waitingForCity = false;
    public boolean waitingForCurrency = false;

    public String process(String command) {

        if (waitingForCity) {
            waitingForCity = false;
            return weatherService.getWeather(command);
        }

        if (waitingForCurrency) {
            waitingForCurrency = false;
            return exchangeService.getRate(command);
        }

        if (command.startsWith("/list")) {
            return """
                    Список существующих команд:
                    /list - список команд
                    /weather - погода
                    /exchange - курс к рублю
                    /quit - выход
                    """;
        }

        if (command.startsWith("/weather")) {
            waitingForCity = true;
            return "Введите город";
        }

        if (command.startsWith("/exchange")) {
            waitingForCurrency = true;
            return "Введите код валюты (например USD, EUR)";
        }

        if (command.startsWith("/quit")) {
            return "QUIT";
        }

        return "Неизвестная команда. Введите /list для получения списка команд.\n";
    }

}
