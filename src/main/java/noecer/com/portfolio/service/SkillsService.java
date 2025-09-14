package noecer.com.portfolio.service;

import java.util.List;
import noecer.com.portfolio.model.SkillsEntity;
import noecer.com.portfolio.repository.SkillsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SkillsService {
    //Declarar la variable de instancia
    private final SkillsRepository skillsRepository;
    
    @Autowired
    public SkillsService (SkillsRepository skillsRepository){
        this.skillsRepository = skillsRepository;
    }
    
    //Trae los skills habilitados
    public List<SkillsEntity> getSkills (Boolean enabled){
        return skillsRepository.findByEnabledOrderByPositionAsc(enabled);
    }
    
    //Trae los skills habilitados y VISIBLES
    public List<SkillsEntity> getSkillsVisible (Boolean enabled){
        return skillsRepository.findByEnabledAndHiddenOrderByPositionAsc(enabled, 1);
    }
    
    public SkillsEntity saveSkills(SkillsEntity skills)
    {
        return skillsRepository.save(skills);
    }
    
    public SkillsEntity updateSkills(SkillsEntity skills)
    {
        //Encontrar el registro por el ID
        SkillsEntity rowSkills = skillsRepository.findById(skills.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Skill no encontrado"));
        //Actualizar los campos
        rowSkills.setName(skills.getName());
        rowSkills.setAlias(skills.getAlias());
        rowSkills.setPercentage(skills.getPercentage());
        rowSkills.setPosition(skills.getPosition());
        rowSkills.setHidden(skills.getHidden());
        
        //Guardar los datos en la BD
        return skillsRepository.save(rowSkills);
        
    }
}
