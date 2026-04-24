package com.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	
	@GetMapping("/view")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')") 
    public String viewData() {
        return "Cualquier usuario autenticado puede ver esto.";
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')") 
    public String updateData() {
        return "Solo los ADMIN pueden modificar datos.";
    }
    
    @DeleteMapping("/delete")
    @PreAuthorize("hasAuthority('WRITE_PRIVILEGE')")
    public String deleteData() {
        return "Se requiere el permiso específico de escritura.";
    }

}
