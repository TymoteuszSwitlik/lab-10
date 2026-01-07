package pl.lab.jpademo.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperature;
    private double humidity;

    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public WeatherData() {}

    public WeatherData(double temperature, double humidity, LocalDateTime dateTime, Location location) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.dateTime = dateTime;
        this.location = location;
    }

    public Long getId() { return id; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
