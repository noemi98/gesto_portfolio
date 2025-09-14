package noecer.com.portfolio.controller;

import java.util.List;
import noecer.com.portfolio.model.FeatureEntity;
import noecer.com.portfolio.service.FeatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FeatureController {
    
    private final FeatureService featureService;
    
    @Autowired
    public FeatureController(FeatureService featureService) {
        this.featureService = featureService;
    }
    
    @RequestMapping("/features")
    public ModelAndView getFeatures(Boolean enabled) {
        List<FeatureEntity> activeFeatures = featureService.getFeatures(true);
        
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("features"); // Nombre de la vista
        modelAndView.addObject("features", activeFeatures); // Pasar la lista al modelo

        return modelAndView;
    }
    
    @RequestMapping("/newFeature")
    public String saveFeature (FeatureEntity feature){
        //Asiganr el valor de enabled por defecto
        if(feature.getEnabled() == null){
            feature.setEnabled(true);
        }
        featureService.saveFeature(feature);
        
        // Redirige a tareaListarPag
        return "redirect:/features";
    }
    
    @RequestMapping("/editFeature")
    public String updateFeature(FeatureEntity feature){
        featureService.updateFeature(feature);
        return "redirect:/features";
    }
    
    @RequestMapping("/deleteFeature")
    public String deleteFeature(FeatureEntity feature){
        featureService.deleteFeature(feature);
        return "redirect:/features";
    }
}
