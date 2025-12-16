package com.bolsadeideas.springboot.backend.apirest.controllers;  

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;  
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;  
import org.springframework.web.bind.annotation.RequestBody;  
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.banvenez.scbdvservicios.dto.BitacoraDTO;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import com.bolsadeideas.springboot.backend.apirest.models.services.BitacoraService;

@CrossOrigin(origins = "*")
@RestController  
@RequestMapping("/api")  
public class BitacoraController {  

    @Autowired  
    private BitacoraService bitacoraService;  

    @PostMapping("/insertarbitacora")  
    public ResponseEntity<ResponseModel> insertarBitacora(@RequestBody BitacoraDTO bitacoraDTO) {  
        ResponseModel response = bitacoraService.insertarBitacora(bitacoraDTO);  
        return ResponseEntity.status(response.getStatus()).body(response);  
    }  
    
    @GetMapping(value = "/consultartodo")  
    public ResponseModel mostrarCobradores() {  
        return bitacoraService.consultarTodo();
    } 

    @GetMapping("/consultarporfechas")
    public ResponseEntity<ResponseModel> consultarPorFechas(
            @RequestParam("fechaInicio") @DateTimeFormat(pattern = "dd/MM/yyyy") Date fechaInicio,
            @RequestParam("fechaFin") @DateTimeFormat(pattern = "dd/MM/yyyy") Date fechaFin) {
        ResponseModel response = bitacoraService.consultarPorFechas(fechaInicio, fechaFin);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/consultarporpalabra")
    public ResponseEntity<ResponseModel> consultarPorPalabra(@RequestParam String palabra) {
        ResponseModel response = bitacoraService.consultarPorPalabra(palabra);
        return ResponseEntity.status(response.getStatus()).body(response);
    }
}