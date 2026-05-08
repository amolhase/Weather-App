package com.example.wheatherapp.repository;

import com.example.wheatherapp.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<Weather, Long> {
}
