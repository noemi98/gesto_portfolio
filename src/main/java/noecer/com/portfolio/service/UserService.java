package noecer.com.portfolio.service;

import noecer.com.portfolio.model.UserEntity;
import noecer.com.portfolio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    
    @Autowired
    public UserService (UserRepository userRepository){
        this.userRepository = userRepository;
    }
    
    //Validar las credenciales
    public boolean validateCredentials (String username, String password){
        UserEntity user = userRepository.findByUsername(username);
        
        //Verificar si el usuario existe y la contraseña es correcta
        return user != null && user.getPassword().equals(password);
    }
}
