package org.nikon.weather_java.repositories.adapters;

import java.util.List;
import java.util.Optional;

import org.nikon.weather_java.entities.Weather;
import org.nikon.weather_java.repositories.WeatherRepository;
import org.nikon.weather_java.repositories.jpa.WeatherJpaRepo;

public class PgWeatherRepo implements WeatherRepository {

    private final WeatherJpaRepo jpaRepo;

    public PgWeatherRepo(WeatherJpaRepo jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Weather> findAll() {
        return jpaRepo.findAll();
    }

    @Override
    public Optional<Weather> findById(Long id) {
        return jpaRepo.findById(id);
    }

    @Override
    public Weather save(Weather weather) {
        return jpaRepo.save(weather);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepo.existsById(id);
    }
}
