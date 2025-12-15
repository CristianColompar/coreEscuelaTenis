package com.coreEscuelaTenis.jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Socio;

@Repository
public interface SocioJPARepository extends JpaRepository<Socio, String>{
	
	@NativeQuery("Select * from public.\"SOCIOS\" WHERE \"NIF\" LIKE ?1")
	public List<Socio> obtenerSocioNif(String nif);
	
	@NativeQuery("Select * from public.\"SOCIOS\"")
	public List<Socio> obtenerTodosSocios();
	
	@NativeQuery("Select * from public.\"HISTORIAL_PAGOS\" WHERE \"NIF\" LIKE ?1")
	public List<Pagos> obtenerHistorialPagos(String nif);
}
