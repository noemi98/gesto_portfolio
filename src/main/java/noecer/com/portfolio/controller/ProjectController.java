package noecer.com.portfolio.controller;

import java.util.List;
import noecer.com.portfolio.model.ProjectEntity;
import noecer.com.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ProjectController {
    
    private final ProjectService projectService;
    
    @Autowired
    public ProjectController (ProjectService projectService){
        this.projectService = projectService;
    }
    
    @RequestMapping("/projects")
    public ModelAndView getProjects (Boolean enabled){
        List<ProjectEntity> activeProjects = projectService.getProjects(true);
        
        ModelAndView mv = new ModelAndView();
        mv.setViewName("projects");
        mv.addObject("projects", activeProjects);
        
        return mv;
    }
    
    @RequestMapping("/newProject")
    public String saveFeature (ProjectEntity project){
        //Asignar el valor de enabled por defecto
        if(project.getEnabled() == null){
            project.setEnabled(true);
        }
        projectService.saveProject(project);
        
        // Redirige a tareaListarPag
        return "redirect:/projects";
    }
    
    @RequestMapping("/editProject")
    public String updateSkills(ProjectEntity projects){
        projectService.updateProject(projects);
        return "redirect:/projects";
    }
}
