package com.coreEscuelaTenis.jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

import com.coreEscuelaTenis.models.Pista;

@Repository
public interface PistasJPARepository extends JpaRepository<Pista, Integer>{
	
	@NativeQuery("Select * from public.\"PISTA\" ORDER BY \"ID\" ASC")
	List<Pista> obtenerPistas() throws Exception;
	
}
