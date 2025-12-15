package com.coreEscuelaTenis.repository;

import java.util.List;

import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Socio;

public interface SocioRepository{
	
	public Socio getSocioNif(String nif) throws Exception;
	
	public boolean altaSocio(Socio s) throws Exception;
	
	public boolean modificarSocio(Socio s) throws Exception;
	
	public boolean borrarSocio(String nifSocio) throws Exception;
	
	public List<Socio> buscarSocios(String nombre, String apellido1, String apellido2) throws Exception;

	boolean marcarMesPagado(int idMes) throws Exception;
	
//	public Socio getSocioNifCriteria(String nif) throws Exception;
	
}
