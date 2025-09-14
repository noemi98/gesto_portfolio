package noecer.com.portfolio.repository;

import java.util.List;
import noecer.com.portfolio.model.FeatureEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FeatureRepository extends JpaRepository<FeatureEntity, Long>{
    List<FeatureEntity> findByEnabled (Boolean enabled);
    List<FeatureEntity> findByEnabledAndHidden(Boolean enabled, int hidden);
}
