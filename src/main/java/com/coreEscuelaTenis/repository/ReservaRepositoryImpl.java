package com.coreEscuelaTenis.repository;

import java.sql.Connection;
//import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.coreEscuelaTenis.exceptions.ConexionBDException;
import com.coreEscuelaTenis.models.Pista;
import com.coreEscuelaTenis.models.Reserva;
import com.coreEscuelaTenis.models.Socio;
import com.coreEscuelaTenis.service.SocioService;

@Repository
public class ReservaRepositoryImpl implements ReservaRepository{
	
	private Logger log = LoggerFactory.getLogger(ReservaRepositoryImpl.class);
	
	private Connection getConexion() throws ConexionBDException{
		final String url = "jdbc:postgresql://localhost:5432,localhost:5432/postgres?targetServerType=primary";
		Connection con = null;
		try {
			con = DriverManager.getConnection(url, "postgres", "restServiceApi11");
		} catch(SQLException e) {
			log.error("Error conectando a la base de datos: "+e.getMessage(), e);
			throw new ConexionBDException("Error conectando a la base de datos: "+e.getMessage(), e);
		}
		
		return con;
	}
	
	@Override
	public List<Reserva> obtenerReservas(Reserva rFlitro) throws Exception{
		
		Connection con = null;
		ResultSet rs = null;
		
		List<Reserva> reservas = new ArrayList<>();
		
		try {
			con = getConexion();
			StringBuilder sb = new StringBuilder("select * from public.\"RESERVA\"");
			Optional<String> opNif = Optional.ofNullable(rFlitro.getNif());
			Optional<Integer> opPista = Optional.ofNullable(rFlitro.getPista());
			Optional<Date> opFecha = Optional.ofNullable(rFlitro.getFecha());
			
			opNif.ifPresent(nif -> sb.append(" WHERE \"NIF\" LIKE UPPER(?)"));
			opPista.ifPresent(pista -> sb.append(" and \"PISTA\" = ?"));
			opFecha.ifPresent(fecha -> sb.append(" and \"FECHA\" = ?"));
			
			PreparedStatement ps = con.prepareStatement(sb.toString());
			
			opNif.ifPresent(nif -> {
				try {
					ps.setString(1, nif);
				} catch (SQLException e) {
					log.error("error añadiendo el parámetro: "+e.getMessage(), e);
				}
			});
			
			
			opPista.ifPresent(pista -> {
				try {
					ps.setInt(2, pista);
				} catch (SQLException e) {
					log.error("error añadiendo el parámetro: "+e.getMessage(), e);
				}
			});
			
			opFecha.ifPresent(fecha -> {
				try {
					Timestamp tsp = new Timestamp(fecha.getTime());
					ps.setTimestamp(3, tsp);
				} catch (SQLException e) {
					log.error("error añadiendo el parámetro: "+e.getMessage(), e);
				}
			});
			
			SimpleDateFormat sdf = new SimpleDateFormat("MM/DD/YYYY hh:mm:ss");
			Timestamp tsp = null;
			rs = ps.executeQuery();
			while(rs.next()) {
				Reserva r = new Reserva();
				r.setId(rs.getInt(1));
				r.setNif(rs.getString(2));
				r.setPista(rs.getInt(3));
				tsp = new Timestamp(rs.getTimestamp(4).getTime());
				r.setFecha(new Date(tsp.getTime()));
				reservas.add(r);
			}
			
			ps.close();
			return reservas;
			
		}catch (Exception e) {
			log.error("Ha ocurrido un error interno al obtener las reservas: "+e.getMessage(), e);
			throw e;
		}finally {
			if(con != null && !con.isClosed()) {
				con.close();
			}
			
			if(rs != null && !rs.isClosed()) {
				rs.close();
			}
		}
		
	}
	
	@Override
	public boolean crearReserva(Reserva r) throws Exception {
		
		boolean ok = false;
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			StringBuilder sb = new StringBuilder("Insert into public.\"RESERVA\" (\"NIF\", \"PISTA\",  \"FECHA\") VALUES (?,?,?) ");
			
			con = this.getConexion();
			ps = con.prepareStatement(sb.toString());
			ps.setString(1, r.getNif());
			ps.setInt(2, r.getPista());
			ps.setTimestamp(3, new Timestamp(r.getFecha().getTime()));
			int res = ps.executeUpdate();
			ok = res == 1 ? true : false;
			ps.close();
			
		}catch (ConexionBDException e) {
			throw e;
		}catch (Exception e) {
			throw e;
		}finally {
			if(con != null) {
				if(!con.isClosed()) {
					con.close();
				}
			}
		}
		
		return ok;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
