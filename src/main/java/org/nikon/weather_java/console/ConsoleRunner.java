package org.nikon.weather_java.console;

import org.nikon.weather_java.entities.Weather;
import org.nikon.weather_java.services.WeatherService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
@ConditionalOnProperty(name = "app.console.enabled", havingValue = "true", matchIfMissing = true)
public class ConsoleRunner implements CommandLineRunner {

    private final WeatherService service;

    public ConsoleRunner(WeatherService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            if (!sc.hasNextLine()) break;
            printMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> listAll();
                case "2" -> getById(sc);
                case "3" -> create(sc);
                case "4" -> update(sc);
                case "5" -> delete(sc);
                case "0" -> running = false;
                default -> System.out.println("Unknown option");
            }
        }
        System.out.println("Exiting console.");
    }

    private void printMenu() {
        System.out.println("--- Weather Console ---");
        System.out.println("1) List all");
        System.out.println("2) Get by id");
        System.out.println("3) Create");
        System.out.println("4) Update");
        System.out.println("5) Delete");
        System.out.println("0) Exit");
        System.out.print("Select: ");
    }

    private void listAll() {
        List<Weather> all = service.findAll();
        if (all.isEmpty()) System.out.println("(no records)");
        else all.forEach(w -> System.out.println(w.toString()));
    }

    private void getById(Scanner sc) {
        System.out.print("id: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        Optional<Weather> w = service.findById(id);
        w.ifPresentOrElse(
                weather -> System.out.println(weather.toString()),
                () -> System.out.println("Not found")
        );
    }

    private void create(Scanner sc) {
        Weather w = readWeatherFromScanner(sc, (Weather) null);
        Weather saved = service.create(w);
        System.out.println("Created: " + saved.toString());
    }

    private void update(Scanner sc) {
        System.out.print("id: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        Optional<Weather> existing = service.findById(id);
        if (existing.isEmpty()) {
            System.out.println("Not found, cannot update");
            return;
        }
        Weather w = readWeatherFromScanner(sc, existing.get());
        Optional<Weather> updated = service.update(id, w);
        updated.ifPresentOrElse(
                weather -> System.out.println("Updated: " + weather.toString()),
                () -> System.out.println("Not found, cannot update")
        );
    }

    private void delete(Scanner sc) {
        System.out.print("id: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        boolean ok = service.delete(id);
        System.out.println(ok ? "Deleted" : "Not found");
    }

    private Weather readWeatherFromScanner(Scanner sc, Weather existing) {
        System.out.print("location: ");
        String locLine = sc.nextLine();
        System.out.print("date: ");
        String dateLine = sc.nextLine();
        System.out.print("p_temp (int): ");
        String pTempLine = sc.nextLine();
        System.out.print("p_pressure (int): ");
        String pPressureLine = sc.nextLine();
        System.out.print("forecast: ");
        String forecastLine = sc.nextLine();
        System.out.print("f_temp (int): ");
        String fTempLine = sc.nextLine();
        System.out.print("f_pressure (int): ");
        String fPressureLine = sc.nextLine();

        String loc = locLine == null ? "" : locLine.trim();
        String date = dateLine == null ? "" : dateLine.trim();
        String forecast = forecastLine == null ? "" : forecastLine.trim();

        Integer p_temp = parseIntInputOrKeep(pTempLine, existing == null ? null : existing.getP_temp());
        Integer p_pressure = parseIntInputOrKeep(pPressureLine, existing == null ? null : existing.getP_pressure());
        Integer f_temp = parseIntInputOrKeep(fTempLine, existing == null ? null : existing.getF_temp());
        Integer f_pressure = parseIntInputOrKeep(fPressureLine, existing == null ? null : existing.getF_pressure());

        Weather w = new Weather();
        if (existing != null && existing.getId() != null) w.setId(existing.getId());

        // For string fields: if trimmed input is empty and existing provided, keep existing value
        if (!loc.isEmpty() || existing == null) w.setLocation(loc.isEmpty() ? null : loc);
        else w.setLocation(existing.getLocation());

        if (!date.isEmpty() || existing == null) w.setDate(date.isEmpty() ? null : date);
        else w.setDate(existing.getDate());

        if (!forecast.isEmpty() || existing == null) w.setForecast(forecast.isEmpty() ? null : forecast);
        else w.setForecast(existing.getForecast());

        w.setP_temp(p_temp);
        w.setP_pressure(p_pressure);
        w.setF_temp(f_temp);
        w.setF_pressure(f_pressure);
        return w;
    }

    private Integer parseIntSafe(String s) {
        try {
            if (s == null || s.isEmpty()) return null;
            return Integer.parseInt(s);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private Integer parseIntInputOrKeep(String rawLine, Integer existing) {
        String s = rawLine == null ? "" : rawLine.trim();
        if (s.isEmpty()) return existing;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
