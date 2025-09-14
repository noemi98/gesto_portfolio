package noecer.com.portfolio.controller;

import java.util.List;
import noecer.com.portfolio.model.AboutmeEntity;
import noecer.com.portfolio.model.FeatureEntity;
import noecer.com.portfolio.model.ProjectEntity;
import noecer.com.portfolio.model.SkillsEntity;
import noecer.com.portfolio.service.AboutmeService;
import noecer.com.portfolio.service.FeatureService;
import noecer.com.portfolio.service.ProjectService;
import noecer.com.portfolio.service.SkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/portfolio")
public class DataController {
    
    @Autowired
    private FeatureService featureService;
    
    //Endpoint para listado de features
    @GetMapping("/features/getdata")
    public ResponseEntity<List<FeatureEntity>> getVisibleFeatures()
    {
        List<FeatureEntity> features = featureService.getFeaturesVisible(true);
        return new ResponseEntity<>(features, HttpStatus.OK);
    }
    
    @Autowired
    private AboutmeService aboutmeService;
    
    //Endpoint para la información sobre mi
    @GetMapping("/aboutme/getdata")
    public ResponseEntity<AboutmeEntity> getAboutme()
    {
        AboutmeEntity aboutme = aboutmeService.getAboutme(true);
        return new ResponseEntity<>(aboutme, HttpStatus.OK);
    }
    
    @Autowired
    private SkillsService skillsService;
    
    //Endpoint para traer los skills
    @GetMapping("/skills/getdata")
    public ResponseEntity<List<SkillsEntity>> getVisibleSkills()
    {
        List<SkillsEntity> skills = skillsService.getSkillsVisible(true);
        return new ResponseEntity<>(skills, HttpStatus.OK);
    }
    
    @Autowired
    private ProjectService projectService;
    
    //Endpoint para trear los proyectos
    @GetMapping("/projects/getdata")
    public ResponseEntity<List<ProjectEntity>> getVisibleProjects()
    {
        List<ProjectEntity> projects = projectService.getProjectsVisible(true);
        return new ResponseEntity<>(projects, HttpStatus.OK);
    }
            
}
