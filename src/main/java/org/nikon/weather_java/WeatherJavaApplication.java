package org.nikon.weather_java;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WeatherJavaApplication {
    public static void main(String[] args) {
        // Load key=value pairs from src/main/resources/.env (if present) and pass them
        // as default properties so Spring can resolve placeholders like ${POSTGRES_PASSWORD}
        Map<String, Object> defaults = new HashMap<>();
        // Try to load .env from classpath root
        try (InputStream is = WeatherJavaApplication.class.getResourceAsStream("/.env")) {
            if (is != null) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        line = line.trim();
                        if (line.isEmpty() || line.startsWith("#")) continue;
                        int eq = line.indexOf('=');
                        if (eq <= 0) continue;
                        String key = line.substring(0, eq).trim();
                        String val = line.substring(eq + 1).trim();
                        if ((val.startsWith("\"") && val.endsWith("\"")) || (val.startsWith("'") && val.endsWith("'"))) {
                            val = val.substring(1, val.length() - 1);
                        }
                        if (!key.isEmpty()) defaults.put(key, val);
                    }
                }
            }
        } catch (Exception e) {
            // ignore - loading .env is best-effort
        }

        SpringApplication app = new SpringApplication(WeatherJavaApplication.class);
        if (!defaults.isEmpty()) app.setDefaultProperties(defaults);
        app.run(args);
    }
}
