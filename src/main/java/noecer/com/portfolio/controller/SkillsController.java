package noecer.com.portfolio.controller;

import java.util.List;
import noecer.com.portfolio.model.SkillsEntity;
import noecer.com.portfolio.service.SkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class SkillsController {
    private final SkillsService skillsService;
    
    @Autowired
    public SkillsController(SkillsService skillsService){
        this.skillsService = skillsService;
    }
    
    @RequestMapping("/skills")
    public ModelAndView getSkills (Boolean enabled){      
        List<SkillsEntity> skillsActive = skillsService.getSkills(true);
        
        ModelAndView mv = new ModelAndView();
        mv.setViewName("skills");
        mv.addObject("skills",skillsActive);
        
        return mv;
    }
    
    @RequestMapping("/newSkill")
    public String saveSkills(SkillsEntity skills){
        //Asiganr el valor de enabled por defecto
        if(skills.getEnabled() == null){
            skills.setEnabled(true);
        }
        skillsService.saveSkills(skills);
        
        // Redirige a tareaListarPag
        return "redirect:/skills";
    }
    
    @RequestMapping("/editSkill")
    public String updateSkills(SkillsEntity skills){
        skillsService.updateSkills(skills);
        return "redirect:/skills";
    }
}
