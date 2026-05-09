package com.smarttravel.observer;

import com.smarttravel.model.City;
import java.util.List;

public interface WeatherObserver {
    void onWeatherUpdated(List<City> updatedCities);
}