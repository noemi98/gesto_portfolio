package noecer.com.portfolio.repository;

import java.util.List;
import noecer.com.portfolio.model.AboutmeEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AboutmeRepository extends JpaRepository<AboutmeEntity, Long>{
    //List<AboutmeEntity> findByEnabled (Boolean enabled);
    AboutmeEntity findFirstByEnabled(Boolean enabled);
}
