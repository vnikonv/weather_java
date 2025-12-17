package org.nikon.weather_java.repositories.adapters;

import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.nikon.weather_java.entities.Weather;
import org.nikon.weather_java.repositories.WeatherRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class MongoWeatherRepo implements WeatherRepository {

    private final MongoTemplate mongoTemplate;
    private static final String COLLECTION = "weather";

    public MongoWeatherRepo(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    private List<Weather> findAllRaw() {
        return mongoTemplate.findAll(Weather.class, COLLECTION);
    }

    private Long nextId() {
        List<Weather> all = findAllRaw();
        return all.stream().map(this::getIdOf).filter(x -> x != null).max(Comparator.naturalOrder()).orElse(0L) + 1L;
    }

    @Override
    public List<Weather> findAll() {
        return findAllRaw();
    }

    @Override
    public Optional<Weather> findById(Long id) {
        Weather w = mongoTemplate.findById(id, Weather.class, COLLECTION);
        return Optional.ofNullable(w);
    }

    @Override
    public Weather save(Weather weather) {
        try {
            if (getIdOf(weather) == null) {
                setIdOf(weather, nextId());
            }
            mongoTemplate.save(weather, COLLECTION);
            return weather;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            Query q = Query.query(Criteria.where("id").is(id));
            mongoTemplate.remove(q, Weather.class, COLLECTION);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private Long getIdOf(Weather w) {
        try {
            Field f = Weather.class.getDeclaredField("id");
            f.setAccessible(true);
            return (Long) f.get(w);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setIdOf(Weather w, Long id) {
        try {
            Field f = Weather.class.getDeclaredField("id");
            f.setAccessible(true);
            f.set(w, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean existsById(Long id) {
        return mongoTemplate.exists(Query.query(Criteria.where("id").is(id)), Weather.class, COLLECTION);
    }
}

