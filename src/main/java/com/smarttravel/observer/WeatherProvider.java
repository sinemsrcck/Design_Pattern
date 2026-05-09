package com.smarttravel.observer;

import com.smarttravel.model.City;
import java.util.ArrayList;
import java.util.List;

public class WeatherProvider {

    // Dinleyicilerin listesi
    private List<WeatherObserver> observers = new ArrayList<>();

    // Şehirlerin listesi
    private List<City> cities;

    public WeatherProvider(List<City> cities) {
        this.cities = cities;
    }

    // Dinleyici ekle
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    // Dinleyici çıkar
    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    // Tüm dinleyicilere haber ver
    private void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.onWeatherUpdated(cities);
        }
    }

    // Şehirlerin hava durumunu güncelle ve dinleyicilere haber ver
    public void updateWeather(List<City> updatedCities) {
        this.cities = updatedCities;
        notifyObservers();
    }

    public List<City> getCities() {
        return cities;
    }
}