package com.banvenez.scbdvservicios.dto;
import lombok.Data;

@Data
public class LoteDTO {

	 private String numeroDeCuenta;      // Para NUMERO_DE_CUENTA  
	    private String vef;                  // Para VEF  
	    private Double montoTransaccion;     // Para MONTO_TRANSACCION  
	    private String tipoMovimiento;       // Para TIPO_MOVIMIENTO  
	    private String serialOperacion;      // Para SERIAL_OPERACION  
	    private String referencia;            // Para REFERENCIA  
	    private String codigoOperacion;       // Para CODIGO_OPERACION  
	    private String referencia2;           // Para REFERENCIA2  
	    private String tipoDocumento;         // Para TIPO_DOCUMENTO  
	    private String cedula;                // Para CEDULA  

}
