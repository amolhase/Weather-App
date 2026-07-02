package com.example.wheatherapp.controller;

import com.example.wheatherapp.entity.Weather;
import com.example.wheatherapp.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @PostMapping
    public Weather createWeather(@RequestBody Weather weather) {
        return weatherService.saveWeather(weather);
    }

    @GetMapping
    public List<Weather> getAllWeather(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return weatherService.getAllWeather(page, size);
    }

    @GetMapping("/{id}")
    public Weather getWeatherById(@PathVariable Long id) {
        return weatherService.getWeatherById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found"));
    }

    @PutMapping("/{id}")
    public Weather updateWeather(
            @PathVariable Long id,
            @RequestBody Weather weather) {

        return weatherService.updateWeather(id, weather);
    }

    @DeleteMapping("/{id}")
    public String deleteWeather(@PathVariable Long id) {

        weatherService.deleteWeather(id);

        return "Weather deleted successfully";
    }
}
