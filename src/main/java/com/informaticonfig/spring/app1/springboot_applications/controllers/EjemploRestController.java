package com.informaticonfig.spring.app1.springboot_applications.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.springboot_applications.models.dto.ClaseDTO;




@RestController
@RequestMapping("/api")
public class EjemploRestController {
    // /detalles_info es una vista que se debe crear y ver en templates
    @GetMapping( "/detalles_info2")  

    public ClaseDTO detallesinfo2() {
        ClaseDTO usuario1 = new ClaseDTO();
        usuario1.setTitulo("Administrador");
        usuario1.setUsuario("Informatconfig");
        return usuario1;
    }
}
