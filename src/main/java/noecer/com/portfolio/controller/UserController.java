package noecer.com.portfolio.controller;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import noecer.com.portfolio.model.UserEntity;
import noecer.com.portfolio.repository.UserRepository;
import noecer.com.portfolio.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

@Controller
@SessionAttributes("userLogin")
public class UserController {
    
    private final UserService userService;
    
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @GetMapping("/login")
    public String viewLogin(){
        return "login";
    }
    
    @RequestMapping("validateLogin")
    public ModelAndView validateLogin (@RequestParam String username,
                                       @RequestParam String password,
                                       HttpSession session){
        
        //Validar las credenciales
        boolean valid = userService.validateCredentials(username, password);
        ModelAndView mv = new ModelAndView();
        
        if(valid){
            session.setAttribute("username", username); //Guardar la sesión
            mv.setViewName("redirect:/home");
        }else{
            mv.setViewName("login");
            mv.addObject("error","Credenciales incorrectas");
        }
        
        return mv;
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
    /*@GetMapping("/users")
    public String getUsers(Model model){
        List<UserEntity> users = userRepository.findAll(); //Obtener todos los usuarios
        model.addAttribute("users", users); //Añadir a la vista
        return "users";
    }*/
    
    
}
