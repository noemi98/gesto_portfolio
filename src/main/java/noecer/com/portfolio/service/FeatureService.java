package noecer.com.portfolio.service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import noecer.com.portfolio.model.FeatureEntity;
import noecer.com.portfolio.repository.FeatureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FeatureService {
    private final FeatureRepository featureRepository;
    
    @Autowired
    public FeatureService(FeatureRepository featureRepository){
        this.featureRepository = featureRepository;
    }
    
    //Traer los features habilitados
    public List<FeatureEntity> getFeatures (Boolean enabled){
        return featureRepository.findByEnabled(enabled);
    }
    
    //Traer los features habilitados y VISIBLE
    public List<FeatureEntity> getFeaturesVisible (Boolean enabled){
        return featureRepository.findByEnabledAndHidden(enabled, 1);
    }
    
    public FeatureEntity saveFeature(FeatureEntity feature){
        /*FeatureEntity featureSave = featureRepository.save(feature);
        return featureSave;*/
        return featureRepository.save(feature);
    }
    
    public FeatureEntity updateFeature(FeatureEntity feature){
        //Encontrar el registro por el ID
        FeatureEntity rowFeature = featureRepository.findById(feature.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Feature no encontrado"));
        //Actualizar los campos
        rowFeature.setName(feature.getName());
        rowFeature.setHidden(feature.getHidden());
        //Guardar los cambios en la BD
        return featureRepository.save(rowFeature);
    }
    
    public FeatureEntity deleteFeature(FeatureEntity feature){
        FeatureEntity rowFeature = featureRepository.findById(feature.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Feature no encontrado"));
        
        //Actualizar el estado "enabled"
        rowFeature.setEnabled(false);
        
        //Guardar los cambios
        return featureRepository.save(rowFeature);
    }
}
