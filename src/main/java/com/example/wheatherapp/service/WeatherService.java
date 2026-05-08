package com.example.wheatherapp.service;

import com.example.wheatherapp.entity.Weather;
import com.example.wheatherapp.repository.WeatherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    private final WeatherRepository weatherRepository;

    public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public Weather saveWeather(Weather weather) {
        return weatherRepository.save(weather);
    }

    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    public Optional<Weather> getWeatherById(Long id) {
        return weatherRepository.findById(id);
    }

    public Weather updateWeather(Long id, Weather updatedWeather) {

        Weather weather = weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found"));

        weather.setCity(updatedWeather.getCity());
        weather.setTemperature(updatedWeather.getTemperature());
        weather.setCondition(updatedWeather.getCondition());

        return weatherRepository.save(weather);
    }

    public void deleteWeather(Long id) {
        weatherRepository.deleteById(id);
    }
}
