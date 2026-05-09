package com.smarttravel.observer;

import com.smarttravel.model.City;
import com.smarttravel.model.WeatherState;

import java.util.List;
import java.util.Random;

public class WeatherService implements Runnable {

    private WeatherProvider weatherProvider;
    private List<City> cities;
    private Random random = new Random();
    private boolean running = true;

    // Tüm olası hava durumları
    private WeatherState[] weatherStates = WeatherState.values();

    public WeatherService(WeatherProvider weatherProvider, List<City> cities) {
        this.weatherProvider = weatherProvider;
        this.cities = cities;
    }

    @Override
    public void run() {
        while (running) {
            try {
                // 3 saniye bekle
                Thread.sleep(3000);

                // Her şehrin hava durumunu ve sıcaklığını rastgele güncelle
                for (City city : cities) {
                    // Rastgele hava durumu seç
                    WeatherState newState = weatherStates[random.nextInt(weatherStates.length)];
                    city.setCurrentWeatherState(newState);

                    // Rastgele sıcaklık: -10 ile 45 derece arası
                    double newTemp = -10 + (55) * random.nextDouble();
                    newTemp = Math.round(newTemp * 10.0) / 10.0; // 1 ondalık
                    city.setCurrentTemperature(newTemp);
                }

                // WeatherProvider'a haber ver, o da Observer'lara iletir
                weatherProvider.updateWeather(cities);

                System.out.println("Hava durumu güncellendi!");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    // Thread'i durdur
    public void stop() {
        running = false;
    }
}