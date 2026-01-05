package com.informaticonfig.spring.app1.springboot_applications.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.informaticonfig.spring.app1.springboot_applications.models.Empleados;



@Controller
public class EjemploController {
    // /detalles_info es una vista que se debe crear y ver en templates
    @GetMapping("/detalles_info")

    public String info(Model model) {
    Empleados empleado1 = new Empleados("Juan", "Rodriguez",
     "Calle 123", "Desarrollador", 35, 123456789, 001);
        model.addAttribute("Titulo","Detalles del Empleado");
        model.addAttribute("Empleado",empleado1);
    return "detalles_info";
    }
}
