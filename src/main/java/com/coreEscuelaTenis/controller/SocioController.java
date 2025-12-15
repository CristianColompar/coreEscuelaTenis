package com.coreEscuelaTenis.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Pista;
import com.coreEscuelaTenis.models.Reserva;
import com.coreEscuelaTenis.models.Socio;
import com.coreEscuelaTenis.respuestas.RespuestaMsgStatus;
import com.coreEscuelaTenis.service.SocioService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class SocioController {
	
	Logger log = LoggerFactory.getLogger(SocioController.class);
	
	@Autowired
	private SocioService socioService;
	
	@GetMapping(value="/socios/obtenerSocioNif", produces = "application/json")
    private Socio getEmployeeDetails(@RequestParam(name="nifSocio", required = true) String nif) throws Exception {
		try {
			List<Socio> s = socioService.obtenerSocioNif(nif);
			
			if(s.size() > 0) {
				return s.get(0);
			}
			
			return null;
			
		} catch (Exception e) {
			log.error("Error interno al obtener el socio: "+e.getMessage(), e);
			throw e;
		}
    }
	
	@GetMapping(value = "/socios/obtenerSociosNombre", produces = "application/json")
    private List<Socio> obtenerSocioNombre(@RequestParam(name="nombre") String nombre, @RequestParam(name="apellido1", required=false) String apellido1, 
    		@RequestParam(name="apellido2", required=false) String apellido2) throws Exception {
		try {
			return socioService.buscarSocios(nombre, apellido1, apellido2);
		} catch (Exception e) {
			log.error("Error interno al obtener el socio: "+e.getMessage(), e);
			throw e;
		}
    }
	
	@PostMapping(value="/socios/altaSocio", consumes = "application/json")
	private RespuestaMsgStatus altaSocio(@RequestBody Socio socio) throws Exception{

		RespuestaMsgStatus resp = new RespuestaMsgStatus();
		resp.setMsg("ERROR");
		resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
		
		try {
			
			boolean ok = socioService.altaSocio(socio);
			if(ok) {
				resp.setMsg("OK");
				resp.setStatusCode(HttpStatus.OK);
			}
			
		} catch (Exception e) {
			log.error("Error interno al dar de alta el socio: "+e.getMessage(), e);
			throw e;
		}
		return resp;
	}
	
	@PostMapping(value="/socios/modificarSocio", consumes = "application/json")
	private RespuestaMsgStatus modificarSocio(@RequestBody Socio socio) throws Exception{
		
		RespuestaMsgStatus resp = new RespuestaMsgStatus();
		resp.setMsg("ERROR");
		resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
		
		try {
			
			boolean ok = socioService.modificarSocio(socio);
			if(ok) {
				resp.setMsg("OK");
				resp.setStatusCode(HttpStatus.OK);
			}
			
		} catch (Exception e) {
			log.error("Error interno al modificar el socio: "+e.getMessage(), e);
			throw e;
		}
		return resp;
	}
	
	@PostMapping(value="/socios/borrarSocio", produces = "application/json")
	private RespuestaMsgStatus borrarSocio(@RequestParam(name="nifSocio") String nifSocio) throws Exception{
		
		RespuestaMsgStatus resp = new RespuestaMsgStatus();
		resp.setMsg("ERROR");
		resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
		
		try {
			
			boolean ok = socioService.borrarSocio(nifSocio);
			if(ok) {
				resp.setMsg("OK");
				resp.setStatusCode(HttpStatus.OK);
			}
			
		} catch (Exception e) {
			log.error("Error interno al borrar el socio: "+e.getMessage(), e);
			throw e;
		}
		return resp;
	}
	
	@GetMapping(value="/socios/obtenerHistorialPagos", produces = "application/json")
	private List<Pagos> obtenerHistorialPagos(@RequestParam(name="nif") String nif) throws Exception{
		
		try {
			return socioService.obtenerHistorialPagosJPA(nif);
		}catch(Exception e){
			log.error("Error interno al obtener el historial de pagos del socio: "+e.getMessage(), e);
			throw e;
		}
	}
	
	@PostMapping(value="/socios/marcarMesPagado", produces = "application/json")
	private RespuestaMsgStatus marcarMesPagado(@RequestParam(name="id") int id) throws Exception {
		RespuestaMsgStatus resp = new RespuestaMsgStatus();
		resp.setMsg("ERROR");
		resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
		
		try {
			
			boolean ok = socioService.marcarMesPagado(id);
			if(ok) {
				resp.setMsg("OK");
				resp.setStatusCode(HttpStatus.OK);
			}
			
		} catch (Exception e) {
			log.error("Error interno al marcar el mes como pagado: "+e.getMessage(), e);
			throw e;
		}
		return resp;
	}
	
	@GetMapping(value="/socios/obtenerPistas", produces="application/json")
	private List<Pista> obtenerPistas() throws Exception{
		try {
			 return socioService.obtenerPistas();
		}catch (Exception e) {
			log.error("Ha ocurrido un error interno al buscar las pistas: "+e.getMessage(), e);
			throw e;
		}
	}
	
	@PostMapping(value="/socios/obtenerReservas", produces="application/json")
	private List<Reserva> obtenerReservas(@RequestBody(required = true) Reserva r) throws Exception{
		try {
			 return socioService.obtenerReservas(r);
		}catch (Exception e) {
			log.error("Ha ocurrido un error interno al buscar las reservas: "+e.getMessage(), e);
			throw e;
		}
	}
	
	@PostMapping(value="/socios/crearReserva", produces="application/json")
	private RespuestaMsgStatus crearReserva(@RequestBody(required = true) Reserva r) throws Exception{
		try {
			boolean ok = socioService.crearReserva(r);
			RespuestaMsgStatus resp = new RespuestaMsgStatus();
			resp.setStatusCode(HttpStatus.OK);
			resp.setMsg("OK");
			
			if(ok == false) {
				resp.setMsg("ERROR interno al crear la reserva"); 
				resp.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
			return resp;
		}catch (Exception e) {
			log.error("Ha ocurrido un eror interno al crear la reserva: "+e.getMessage(), e);
			throw e;
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
