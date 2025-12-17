package org.nikon.weather_java.config;

import org.nikon.weather_java.repositories.WeatherRepository;
import org.nikon.weather_java.repositories.adapters.MongoWeatherRepo;
import org.nikon.weather_java.repositories.adapters.PgWeatherRepo;
import org.nikon.weather_java.repositories.jpa.WeatherJpaRepo;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class RepositoryConfig {

    @Bean
    public WeatherRepository weatherRepository(
            @Value("${app.repository.type:postgres}") String repoType,
            ObjectProvider<WeatherJpaRepo> jpaRepoProvider,
            ObjectProvider<MongoTemplate> mongoTemplateProvider
    ) {
        if ("mongo".equalsIgnoreCase(repoType)) {
            MongoTemplate mongo = mongoTemplateProvider.getIfAvailable();
            if (mongo == null) {
                throw new IllegalStateException("Mongo repository requested but MongoTemplate bean is not available. Ensure spring-data-mongodb is on the classpath and `spring.data.mongodb.uri` is configured.");
            }
            return new MongoWeatherRepo(mongo);
        }
        WeatherJpaRepo jpa = jpaRepoProvider.getIfAvailable();
        if (jpa == null) {
            throw new IllegalStateException("WeatherJpaRepo bean not available for 'postgres' profile. Ensure JPA is configured and the 'postgres' profile is active.");
        }
        return new PgWeatherRepo(jpa);
    }
}
