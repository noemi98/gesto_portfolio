package noecer.com.portfolio.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
    
    @Autowired
    private Interceptor authInterceptor;
    
    //Configuración de CORS
    @Override
    public void  addCorsMappings (CorsRegistry registry){
        registry.addMapping("/**") //Aplica para todos los endpoints
                .allowedOrigins("http://localhost:3000", "https://www.noecer.com")
                //.allowedOrigins("http://localhost:3000/")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*") // Permite todos los encabezados
                .allowCredentials(true); // Permite credenciales como cookies o cabeceras de autenticación
    }
    
    // Registro del interceptor de autenticación
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**") 
                .excludePathPatterns("/login", "/validateLogin"); 
    }
}
