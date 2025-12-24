package mk.ukim.finki.wp.lab.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import java.util.List;

// baza za drugi rep
@NoRepositoryBean
//crud metodi nasleduva (findAll, findById, save, deleteById...
public interface JpaSpecificationRepository<T, ID> extends JpaRepository<T, ID> {
    List<T> findAll(Specification<T> filter);
    // t-tip na entitet(dish,chef..), id-primaren kluc
}