package noecer.com.portfolio.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class Interceptor implements HandlerInterceptor{
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();
        
        //Permitir el acceso a LOGIN
        if(uri.startsWith("/login") || uri.startsWith("/validateLogin")) {
            return true;
        }
        
        //Verificar sesión activa
        if (session != null && session.getAttribute("username") != null) {
            return true;
        }
        
        //Si no hay sesión, redirigir al LOGIN
        response.sendRedirect("/login");
        return false;
    }
}
