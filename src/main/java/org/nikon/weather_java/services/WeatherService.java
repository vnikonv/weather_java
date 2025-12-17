package org.nikon.weather_java.services;

import org.nikon.weather_java.entities.Weather;
import org.nikon.weather_java.repositories.WeatherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    private final WeatherRepository repository;

    public WeatherService(WeatherRepository repository) {
        this.repository = repository;
    }

    public List<Weather> findAll() {
        return repository.findAll();
    }

    public Optional<Weather> findById(Long id) {
        return repository.findById(id);
    }

    public Weather create(Weather weather) {
        return repository.save(weather);
    }

    public Optional<Weather> update(Long id, Weather weather) {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }
        weather.setId(id);
        return Optional.of(repository.save(weather));
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
