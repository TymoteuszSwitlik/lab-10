package pl.lab.jpademo.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.lab.jpademo.domain.Location;
import pl.lab.jpademo.domain.WeatherData;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


import java.time.LocalDateTime;

@RepositoryRestResource(path = "weather", collectionResourceRel = "weather")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    // nowsze od daty + dla danej lokalizacji
    Page<WeatherData> findByDateTimeGreaterThanEqualAndLocation(
            LocalDateTime dateTime,
            Location location,
            Pageable pageable
    );
}

