package noecer.com.portfolio.service;

import java.util.List;
import noecer.com.portfolio.model.ProjectEntity;
import noecer.com.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProjectService {
    
    //Declarar la variable de instancia
    private final ProjectRepository projectRepository;
    
    @Autowired
    public ProjectService (ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }
    
    //Traer los projects habilitados
    public List<ProjectEntity> getProjects (Boolean enabled){
        return projectRepository.findByEnabledOrderByPositionAsc(enabled);
    }
    
    //Traer los projects habilitados y VISIBLES
    public List<ProjectEntity> getProjectsVisible (Boolean enabled){
        return projectRepository.findByEnabledAndHiddenOrderByPositionAsc(enabled, 1);
    }
    
    public ProjectEntity saveProject(ProjectEntity project){
        /*ProjectEntity projectSave = projectRepository.save(project);
        return projectSave;*/
        return projectRepository.save(project);
    }
    
    public ProjectEntity updateProject(ProjectEntity projects)
    {
        //Encontrar el registro por el ID
        ProjectEntity rowProjects = projectRepository.findById(projects.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Feature no encontrado"));
        //Actualizar los campos
        rowProjects.setTitle(projects.getTitle());
        rowProjects.setSubtitle(projects.getSubtitle());
        rowProjects.setDescriptionxs(projects.getDescriptionxs());
        rowProjects.setDescriptionxl(projects.getDescriptionxl());
        rowProjects.setPosition(projects.getPosition());
        rowProjects.setImage(projects.getImage());
        rowProjects.setFile(projects.getFile());
        rowProjects.setTools(projects.getTools());
        rowProjects.setLink(projects.getLink());
        rowProjects.setCompany(projects.getCompany());
        rowProjects.setDifficulty(projects.getDifficulty());
        rowProjects.setCarousel(projects.getCarousel());
        rowProjects.setHidden(projects.getHidden());

        
        //Guardar los datos en la BD
        return projectRepository.save(rowProjects);
        
    }
}
