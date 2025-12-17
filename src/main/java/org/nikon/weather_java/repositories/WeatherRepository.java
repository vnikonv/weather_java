package org.nikon.weather_java.repositories;

import java.util.List;
import java.util.Optional;

import org.nikon.weather_java.entities.Weather;

public interface WeatherRepository {
    List<Weather> findAll();
    Optional<Weather> findById(Long id);
    Weather save(Weather weather);
    void deleteById(Long id);
    boolean existsById(Long id);
}
