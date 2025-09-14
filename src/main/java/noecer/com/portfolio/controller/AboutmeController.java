package noecer.com.portfolio.controller;

import java.util.List;
import noecer.com.portfolio.model.AboutmeEntity;
import noecer.com.portfolio.service.AboutmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AboutmeController {
    private final AboutmeService aboutmeService;
    
    @Autowired
    public AboutmeController(AboutmeService aboutmeService){
        this.aboutmeService = aboutmeService;
    }
    
    @RequestMapping("/aboutme")
    public ModelAndView getAboutme(Boolean enabled){
        AboutmeEntity activeAboutme = aboutmeService.getAboutme(true);
        
        ModelAndView mv = new ModelAndView();
        mv.setViewName("aboutme");
        mv.addObject("aboutmeData",activeAboutme);
        
        return mv;
    }
    
    @RequestMapping("/editAboutme")
    public String updateAboutme (AboutmeEntity aboutme){
        aboutmeService.updateAboutme(aboutme);
        return "redirect:/aboutme";
    }
}
