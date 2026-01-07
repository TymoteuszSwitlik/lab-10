package pl.lab.jpademo.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.lab.jpademo.domain.Location;


import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    // wyszukiwanie po kraju (stronicowane)
    Page<Location> findByCountry(String country, Pageable pageable);

    // pojedyncza lokalizacja po mieście
    Optional<Location> findByCity(String city);
}
