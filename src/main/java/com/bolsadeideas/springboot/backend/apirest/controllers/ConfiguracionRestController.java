package com.bolsadeideas.springboot.backend.apirest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.banvenez.scbdvservicios.dto.ConfiguracionDTO;
import com.banvenez.scbdvservicios.dto.PageResponse;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import com.bolsadeideas.springboot.backend.apirest.models.services.ConfiguracionService;

@CrossOrigin(origins = "*")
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
    public ResponseModel mostrarConfiguraciones(@RequestParam(required = true) String descValor) {
        return configuracionService.mostrarTodasConfiguraciones(descValor);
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
    
    @GetMapping("/configuracion/{id}")
    public ResponseModel obtenerConfiguracionPorId(@PathVariable Long id) {
        return configuracionService.obtenerConfiguracionPorId(id);
    }
   
    
    @GetMapping(value = "/buscarconfiguracionespaginado")
    public ResponseEntity<PageResponse> buscarConfiguracionesPaginado(
            @RequestParam(required = false) String descValor,   // ← ahora opcional
            @RequestParam(required = false) String modulo,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResponse pageResponse = configuracionService.buscarConfiguracionesPaginado(descValor, modulo, page, pageSize);
        return ResponseEntity.ok(pageResponse);
    }
    
}