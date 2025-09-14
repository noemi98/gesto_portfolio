package noecer.com.portfolio.repository;

import java.util.List;
import noecer.com.portfolio.model.SkillsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsRepository extends JpaRepository<SkillsEntity, Long>{
    List<SkillsEntity> findByEnabledOrderByPositionAsc(Boolean enabled);
    List<SkillsEntity> findByEnabledAndHiddenOrderByPositionAsc(Boolean enabled, int hidden);
}
