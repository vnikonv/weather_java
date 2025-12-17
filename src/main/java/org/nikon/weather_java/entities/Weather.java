package org.nikon.weather_java.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="weather")
public class Weather {
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private String location;

    @Getter
    @Setter
    private String date;

    @Getter
    @Setter
    private Integer p_temp;

    @Getter
    @Setter
    private Integer p_pressure;

    @Getter
    @Setter
    private String forecast;

    @Getter
    @Setter
    private Integer f_temp;

    @Getter
    @Setter
    private Integer f_pressure;

    public Weather(Long id, String location, String date, Integer p_temp, Integer p_pressure, String forecast, Integer f_temp, Integer f_pressure) {
        this.id = id;
        this.location = location;
        this.date = date;
        this.p_temp = p_temp;
        this.p_pressure = p_pressure;
        this.forecast = forecast;
        this.f_temp = f_temp;
        this.f_pressure = f_pressure;
    }

    public Weather() {
    }

    @Override
    public String toString() {
        return "Weather{" +
                "id=" + id +
                ", location='" + location + '\'' +
                ", date='" + date + '\'' +
                ", p_temp=" + p_temp +
                ", p_pressure=" + p_pressure +
                ", forecast='" + forecast + '\'' +
                ", f_temp=" + f_temp +
                ", f_pressure=" + f_pressure +
                '}';
    }
}
