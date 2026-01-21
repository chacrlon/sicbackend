/*
package com.bolsadeideas.springboot.backend.apirest.models.services;


import com.banvenez.scbdvservicios.dto.CobradorDTO;
import com.bolsadeideas.springboot.backend.apirest.models.dao.SicDao;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CobradorService {
    @Autowired
    SicDao sicDao;

    public ResponseModel insertarCobrador(CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin guardarlote en el Service=>{}", datos.toString());

        // Validar que el ID no sea nulo
        if ((datos.getCollector_id() != null)
                && (datos.getCollector_name() != null && !datos.getCollector_name().isEmpty())
                && (datos.getStart_time() != null)
                && (datos.getFinal_time() != null)
                && (datos.getStatus() != null && !datos.getStatus().isEmpty())
                && (datos.getCollection_type() != null && !datos.getCollection_type().isEmpty())) { // Validar nuevo campo

            responseModel = sicDao.insertarCobrador(datos);
        } else {
            log.info("guardarlote Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no validos o en null. Asegúrese de proporcionar todos los campos requeridos");
        }
        return responseModel;
    }

    public ResponseModel mostrarCobradores() {
        ResponseModel responseModel = new ResponseModel();
        responseModel = sicDao.mostrarCobradores();
        return responseModel;
    }

    public ResponseModel actualizarCobrador(CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Actualizando cobrador en el Service => {}", datos.toString());

        if ((datos.getCollector_id() != null)
                && (datos.getCollector_name() != null && !datos.getCollector_name().isEmpty())
                && (datos.getStart_time() != null)
                && (datos.getFinal_time() != null)
                && (datos.getStatus() != null && !datos.getStatus().isEmpty())
                && (datos.getCollection_type() != null && !datos.getCollection_type().isEmpty())) { // Validar nuevo campo

            responseModel = sicDao.actualizarCobrador(datos);
        } else {
            log.info("Datos no válidos o nulos para la actualización del cobrador");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no válidos o nulos para la actualización del cobrador");
        }
        return responseModel;
    }

    public ResponseModel eliminarCobrador(CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin aprobacion en el Service=>{}", datos.toString());
        if ((datos.getCollector_id() != null)) {
            responseModel = sicDao.eliminarCobrador(datos);
        } else {
            log.info("aprobacion Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no validos o en null");
        }
        return responseModel;
    }
}*/

package com.bolsadeideas.springboot.backend.apirest.models.services;

import com.banvenez.scbdvservicios.dto.CobradorDTO;
import com.bolsadeideas.springboot.backend.apirest.models.dao.SicDao;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CobradorService {
    @Autowired
    SicDao sicDao;

    public ResponseModel insertarCobrador(CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin guardarlote en el Service=>{}", datos.toString());

        // Validar que el ID no sea nulo
        if ((datos.getCollector_id() != null)
                && (datos.getCollector_name() != null && !datos.getCollector_name().isEmpty())
                && (datos.getStart_time() != null)
                && (datos.getFinal_time() != null)
                && (datos.getStatus() != null && !datos.getStatus().isEmpty())
                && (datos.getCollection_type() != null && !datos.getCollection_type().isEmpty())) { // Validar nuevo campo

            responseModel = sicDao.insertarCobrador(datos);
        } else {
            log.info("guardarlote Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no validos o en null. Asegúrese de proporcionar todos los campos requeridos");
        }
        return responseModel;
    }

    public ResponseModel mostrarCobradores() {
        ResponseModel responseModel = new ResponseModel();
        responseModel = sicDao.mostrarCobradores();
        return responseModel;
    }

    public ResponseModel actualizarCobrador(Long idOriginal, CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Actualizando cobrador en el Service => ID Original: {}, Nuevo ID: {}", idOriginal, datos.getCollector_id());

        if ((idOriginal != null)
                && (datos.getCollector_id() != null)
                && (datos.getCollector_name() != null && !datos.getCollector_name().isEmpty())
                && (datos.getStart_time() != null)
                && (datos.getFinal_time() != null)
                && (datos.getStatus() != null && !datos.getStatus().isEmpty())
                && (datos.getCollection_type() != null && !datos.getCollection_type().isEmpty())) {

            responseModel = sicDao.actualizarCobrador(idOriginal, datos);
        } else {
            log.info("Datos no válidos o nulos para la actualización del cobrador");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no válidos o nulos para la actualización del cobrador");
        }
        return responseModel;
    }

    public ResponseModel eliminarCobrador(CobradorDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin aprobacion en el Service=>{}", datos.toString());
        if ((datos.getCollector_id() != null)) {
            responseModel = sicDao.eliminarCobrador(datos);
        } else {
            log.info("aprobacion Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(400);
            responseModel.setMessage("Datos no validos o en null");
        }
        return responseModel;
    }
}