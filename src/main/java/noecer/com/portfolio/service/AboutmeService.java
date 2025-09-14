package noecer.com.portfolio.service;

import java.util.List;
import noecer.com.portfolio.model.AboutmeEntity;
import noecer.com.portfolio.repository.AboutmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AboutmeService {
    private final AboutmeRepository aboutmeRepository;
    
    @Autowired
    public AboutmeService(AboutmeRepository aboutmeRepository){
        this.aboutmeRepository = aboutmeRepository;
    }
    
    //Traer la información de mi, habilitada
    public AboutmeEntity getAboutme (Boolean enabled){
        return aboutmeRepository.findFirstByEnabled(enabled);
    }
    
    //Para editar, crear uno nuevo y deshabilitar el anterior
    public AboutmeEntity updateAboutme(AboutmeEntity aboutme){
        //Encontrar el registros por el ID
        AboutmeEntity rowAboutme = aboutmeRepository.findById(aboutme.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        
        //Desahibilitar el registro encontrado
        rowAboutme.setEnabled(false);
        aboutmeRepository.save(rowAboutme);
        
        //Guardar un nuevo registro
        AboutmeEntity newAboutme = new AboutmeEntity();
        newAboutme.setDescription(aboutme.getDescription());
        newAboutme.setEnabled(true);
        
        return aboutmeRepository.save(newAboutme);
    }
}
