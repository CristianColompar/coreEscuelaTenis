package com.coreEscuelaTenis.repository;

import java.util.List;

import com.coreEscuelaTenis.models.Reserva;

public interface ReservaRepository {

	List<Reserva> obtenerReservas(Reserva rFlitro) throws Exception;

	boolean crearReserva(Reserva r) throws Exception;

}
