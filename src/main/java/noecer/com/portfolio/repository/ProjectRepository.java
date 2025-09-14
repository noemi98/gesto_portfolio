package noecer.com.portfolio.repository;

import java.util.List;
import noecer.com.portfolio.model.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long>{
    List<ProjectEntity> findByEnabledOrderByPositionAsc(Boolean enabled);
    List<ProjectEntity> findByEnabledAndHiddenOrderByPositionAsc(Boolean enabled, int hidden);
}
