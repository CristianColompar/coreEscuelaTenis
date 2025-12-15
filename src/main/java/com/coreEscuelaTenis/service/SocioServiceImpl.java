package com.coreEscuelaTenis.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Service;

import com.coreEscuelaTenis.jpa.repository.PagosJPARepository;
import com.coreEscuelaTenis.jpa.repository.PistasJPARepository;
import com.coreEscuelaTenis.jpa.repository.ReservaJPARepository;
import com.coreEscuelaTenis.jpa.repository.SocioJPARepository;
import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Pista;
import com.coreEscuelaTenis.models.Reserva;
import com.coreEscuelaTenis.models.Socio;
import com.coreEscuelaTenis.repository.PagosRepository;
import com.coreEscuelaTenis.repository.ReservaRepository;
import com.coreEscuelaTenis.repository.SocioRepository;

@Service
public class SocioServiceImpl implements SocioService {

	@Autowired
	private SocioRepository socioRep;
	
	@Autowired
	private SocioJPARepository socioJPARep;
	
	@Autowired
	private PagosJPARepository pagosJPARep;
	
	@Autowired
	private PagosRepository pagosRepository;
	
	@Autowired
	private PistasJPARepository pistasJPARep;
	
	@Autowired
	private ReservaRepository reservaRep;
	
	@Autowired
	private ReservaJPARepository reservaJPARep;

	@Override
	public Socio getSocioNif(String nif) throws Exception{
		return socioRep.getSocioNif(nif);
	}
	
	@Override
	public List<Socio> obtenerSocioNif(String nif) throws Exception{
		return socioJPARep.obtenerSocioNif(nif);
	}
	
	@Override
	public List<Socio> obtenerTodosSocios() throws Exception{
		return socioJPARep.obtenerTodosSocios();
	}
	
	@Override
	public void addNewMesNoPagado(List<Pagos> listaPagos) throws Exception{
//		pagosJPARep.saveAll(listaPagos);
		pagosRepository.addMesesNoPagados(listaPagos);
	}

	@Override
	public List<Socio> buscarSocios(String nombre, String apellido1, String apellido2) throws Exception {
		return socioRep.buscarSocios(nombre, apellido1, apellido2);
	}

	@Override
	public boolean altaSocio(Socio s) throws Exception {
		return socioRep.altaSocio(s);
	}

	@Override
	public boolean modificarSocio(Socio s) throws Exception {
		return socioRep.modificarSocio(s);
	}

	@Override
	public boolean borrarSocio(String nifSocio) throws Exception {
		return socioRep.borrarSocio(nifSocio);
	}

	@Override
	public List<Pagos> obtenerHistorialPagosJPA(String nif) {
		return socioJPARep.obtenerHistorialPagos(nif);
	}
	
	@Override
	public boolean marcarMesPagado(int idMes) throws Exception{
		return socioRep.marcarMesPagado(idMes);
	}

	@Override
	public List<Pista> obtenerPistas() throws Exception {
		return pistasJPARep.obtenerPistas();
	}

	@Override
	public List<Reserva> obtenerReservas(Reserva rFiltro) throws Exception {
		return reservaRep.obtenerReservas(rFiltro);
	}

	@Override
	public boolean crearReserva(Reserva r) throws Exception {
		return reservaRep.crearReserva(r);
	}
	
	
}
