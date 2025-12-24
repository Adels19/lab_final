package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepository extends JpaSpecificationRepository<Chef,Long> {
//    List<Chef> findAll();
//    Optional<Chef> findById(Long id);
//    Chef save(Chef chef);
//    void deleteById(Long id);
}
