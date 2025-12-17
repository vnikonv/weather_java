package org.nikon.weather_java.repositories.jpa;

import org.nikon.weather_java.entities.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherJpaRepo extends JpaRepository<Weather, Long> {

}
