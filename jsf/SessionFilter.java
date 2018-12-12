/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.edu.web.carleasing.view.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Java-VS
 */
//el filtro solo funciona en la carpeta /app
@WebFilter(filterName = "SessionFilter", urlPatterns = {"/app/*"})
public class SessionFilter implements Filter {
    
    public static final String USER_SESSION_ATTRIBUTE_NAME = "usuario";
    
    private String contextPath = "";
    
    //obligado implementar de Filter
    
   
    public SessionFilter() {
    }    
    
     @Override
    public void init(FilterConfig filterConfig) throws ServletException{        
      contextPath = filterConfig.getServletContext().getContextPath();
    }
    
    @Override
   public void destroy() {  
       //se hace cuando se detiene el servidor
    }

   
 
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {
        
        //FilterChain, agrega funcionalidad
        //continua con el proceso del request
        //antes de esto llama al rekest
        //chain.doFilter(request, response);
        //despues de esto llama al response, ejem: agregar caché, wraper de descarga
        
        if(isValid(request)){
            //para q llegue al servlet
          chain.doFilter(request, response);  
        }else{
            invalidRequest(response);
        }
        
    }

  private boolean isValid(ServletRequest request){
      //downcasting para obtener la sesion del usuario
      boolean resultado = true;
      if(request instanceof HttpServletRequest){
          HttpServletRequest req = (HttpServletRequest)request;
          HttpSession session = req.getSession();
          resultado = session.getAttribute(USER_SESSION_ATTRIBUTE_NAME) != null;
          
      }
      
      return resultado;
      
  }
  
  private void invalidRequest(ServletResponse response) throws IOException{
      
      if(response instanceof HttpServletResponse){
          HttpServletResponse resp = (HttpServletResponse)response;
          //asegura el contexto del nombre de la app
          resp.sendRedirect(resp.encodeRedirectURL(contextPath + "/error.xhtml"));
      }
      
  }
  
   
}
