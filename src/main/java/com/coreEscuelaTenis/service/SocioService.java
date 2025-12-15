package com.coreEscuelaTenis.service;

import java.util.ArrayList;
import java.util.List;

import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Pista;
import com.coreEscuelaTenis.models.Reserva;
import com.coreEscuelaTenis.models.Socio;

public interface SocioService {
	
	public Socio getSocioNif(String nif) throws Exception;
	
	public List<Socio> obtenerSocioNif(String nif) throws Exception;
	
	public boolean altaSocio(Socio s) throws Exception;
	
	public boolean modificarSocio(Socio s) throws Exception;
	
	public boolean borrarSocio(String nifSocio) throws Exception;
	
	public List<Socio> buscarSocios(String nombre, String apellido1, String apellido2) throws Exception;
	
	public List<Pagos> obtenerHistorialPagosJPA(String nif);

	boolean marcarMesPagado(int idMes) throws Exception;

	List<Socio> obtenerTodosSocios() throws Exception;

	void addNewMesNoPagado(List<Pagos> listaPagos) throws Exception;
	
	List<Pista> obtenerPistas() throws Exception;
	
	List<Reserva> obtenerReservas(Reserva rFiltro) throws Exception;
	
	boolean crearReserva(Reserva r) throws Exception;

}
