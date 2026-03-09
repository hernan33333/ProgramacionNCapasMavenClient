/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.HMartinezProgramacionNCapasMaven.Controller;

import com.alien07.HMartinezProgramacionNCapasMaven.ML.Direccion;
import com.alien07.HMartinezProgramacionNCapasMaven.ML.Pais;
import com.alien07.HMartinezProgramacionNCapasMaven.ML.Result;
import com.alien07.HMartinezProgramacionNCapasMaven.ML.Rol;
import com.alien07.HMartinezProgramacionNCapasMaven.ML.Usuario;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author Alien 7
 */
@Controller
@RequestMapping("usuario")
public class UsuarioController {
    
    private static String rutaBase = "http://localhost:4000";
    
    @GetMapping()// localhost:8080/usuario
    public String Index(Model model) {
        
        RestTemplate restTemplate = new RestTemplate();
        
        ResponseEntity<Result<Usuario>> responseEntity = restTemplate.exchange(rutaBase + "/api/usuario",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Usuario>>(){});
        
        if (responseEntity.getStatusCode().value() == 200) {
            
            Result result = responseEntity.getBody();
            model.addAttribute("usuarios", result.objects);
            
        }
        
        ResponseEntity<Result<Rol>> responseEntityRol = restTemplate.exchange(rutaBase + "/api/rol",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Rol>>(){});
        
        if (responseEntityRol.getStatusCode().value() == 200) {
            
            Result result = responseEntityRol.getBody();
            model.addAttribute("roles", result.objects);
            
        }
        model.addAttribute("usuarioBusqueda", new Usuario());

        return "Usuario";

    }
    
    @GetMapping("getbyid/{idusuario}")
    public String GetById(@PathVariable("idusuario") int IdUsuario, Model model) {

        RestTemplate restTemplate = new RestTemplate();
        
        ResponseEntity<Result<Usuario>> responseEntityUsuario = restTemplate.exchange(rutaBase + "/api/usuario/" + IdUsuario,
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Usuario>>(){});
        
        if (responseEntityUsuario.getStatusCode().value() == 200) {
         
            Result resultUsuario = responseEntityUsuario.getBody();
            model.addAttribute("usuario", resultUsuario.object);
            model.addAttribute("direccion", new Direccion());
        }
        
        ResponseEntity<Result<Pais>> responseEntityPais = restTemplate.exchange(rutaBase + "/api/pais",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Pais>>(){});
        
        if (responseEntityPais.getStatusCode().value() == 200) {
           
            Result resultPais = responseEntityPais.getBody();
            model.addAttribute("paises", resultPais.objects);
            
        }

        ResponseEntity<Result<Rol>> responseEntityRol = restTemplate.exchange(rutaBase + "/api/rol",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Rol>>(){});
        
        if (responseEntityRol.getStatusCode().value() == 200) {
            
            Result resultRol = responseEntityRol.getBody();
            model.addAttribute("roles", resultRol.objects);
            
        }
        
        return "UsuarioDetail";

    }

}
