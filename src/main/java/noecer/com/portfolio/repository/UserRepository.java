package noecer.com.portfolio.repository;

import noecer.com.portfolio.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<UserEntity, Long>{
    // Puedes agregar consultas personalizadas si es necesario
    UserEntity findByUsername(String username);  // Buscar por username
}