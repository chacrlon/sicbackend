package com.bolsadeideas.springboot.backend.apirest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.banvenez.scbdvservicios.dto.ConfiguracionDTO;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import com.bolsadeideas.springboot.backend.apirest.models.services.ConfiguracionService;

import java.util.Map;

@CrossOrigin(origins = "*")  // Permitir solicitudes desde Angular
@RestController
@RequestMapping("/api")
public class ConfiguracionRestController {

    @Autowired
    private ConfiguracionService configuracionService;

    @PostMapping(value = "/insertarconfiguracion")
    public ResponseModel insertarConfiguracion(@RequestBody ConfiguracionDTO datos) {
        System.out.println("Datos recibidos en el servidor: " + datos);
        return configuracionService.insertarConfiguracion(datos);
    }

    @GetMapping(value = "/mostrarconfiguraciones")
    public ResponseModel mostrarConfiguraciones() {
        return configuracionService.mostrarTodasConfiguraciones();
    }

    @PutMapping(value = "/actualizarconfiguracion/{id}")
    public ResponseModel actualizarConfiguracion(@RequestBody ConfiguracionDTO datos, @PathVariable Long id) {
        datos.setId(id);
        return configuracionService.actualizarConfiguracion(datos);
    }

    @DeleteMapping(value = "/eliminarconfiguracion/{id}")
    public ResponseModel eliminarConfiguracion(@PathVariable Long id) {
        ConfiguracionDTO datos = new ConfiguracionDTO();
        datos.setId(id);
        return configuracionService.eliminarConfiguracion(datos);
    }

    @GetMapping(value = "/buscarconfiguracionbymodulo/{modulo}")
    public ResponseModel buscarPorModulo(@PathVariable String modulo) {
        return configuracionService.buscarPorModulo(modulo);
    }
}