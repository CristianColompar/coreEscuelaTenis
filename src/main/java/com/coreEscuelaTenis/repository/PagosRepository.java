package com.coreEscuelaTenis.repository;

import java.util.List;

import com.coreEscuelaTenis.models.Pagos;

public interface PagosRepository {
	
	public void addMesesNoPagados(List<Pagos> listaPagos) throws Exception;

}
