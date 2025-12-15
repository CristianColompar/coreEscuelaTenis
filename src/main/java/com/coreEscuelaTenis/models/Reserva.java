package com.coreEscuelaTenis.models;

//import java.sql.Date;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="RESERVA")
public class Reserva {
	
	@Id
	@Column(name="ID")
	private Integer id;
	
	@Column(name="NIF")
	private String nif;
	
	@Column(name="PISTA")
	private Integer pista;
	
	@Column(name="FECHA")
	private Date fecha;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public Integer getPista() {
		return pista;
	}

	public void setPista(Integer pista) {
		this.pista = pista;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
}
