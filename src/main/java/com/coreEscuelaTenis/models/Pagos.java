package com.coreEscuelaTenis.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="HISTORIAL_PAGOS")
public class Pagos {
	
	@Id
	@Column(name="ID")
	private int id;
	
	@Column(name="NIF")
	private String nif;
	
	@Column(name = "MES")
	private Date mes;
	
	@Column(name = "PAGADO")
	private String pagado;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public Date getMes() {
		return mes;
	}

	public void setMes(Date mes) {
		this.mes = mes;
	}

	public String getPagado() {
		return pagado;
	}

	public void setPagado(String pagado) {
		this.pagado = pagado;
	}
	
	
	
	

}
