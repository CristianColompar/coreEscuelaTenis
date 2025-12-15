package com.coreEscuelaTenis.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Repository;

import com.coreEscuelaTenis.exceptions.ConexionBDException;
import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Socio;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@Repository
public class SocioRepositoryImpl implements SocioRepository {
	
//	 @Autowired
//	 SessionFactory sessionFactory;
	
	private Logger log = LoggerFactory.getLogger(SocioRepositoryImpl.class);
	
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
	public Socio getSocioNif(String nif) throws Exception{
		
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Socio s = new Socio();
		
		try {
			con = this.getConexion();
			ps = con.prepareStatement("Select * from public.\"SOCIOS\" WHERE \"NIF\" LIKE ?");
			ps.setString(1, nif);
			
			rs = ps.executeQuery();
			rs.next();
			s.setNif(rs.getString(1));
			s.setNombre(rs.getString(2));
			s.setApellido1(rs.getString(3));
			s.setApellido2(rs.getString(4));
			s.setCorreo(rs.getString(5));
			s.setTelefono(rs.getString(6));
			s.setDireccion(rs.getString(7));
			return s;
		}catch (ConexionBDException ce) {
			throw ce;
		}catch (Exception e) {
			throw e;
		}finally {
			if(con != null) {
				if(!con.isClosed()) {
					con.close();
				}
			}
			
			if(ps != null) {
				if(!ps.isClosed()) {
					ps.close();
				}
			}
			
			if(rs != null) {
				if(!rs.isClosed()) {
					rs.close();
				}
			}
		}
	}
	
	@Override
	public boolean altaSocio(Socio s) throws Exception {
		
		boolean ok = false;
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			StringBuilder sb = new StringBuilder("Insert into public.\"SOCIOS\" (\"NIF\", \"NOMBRE\", \"APELLIDO1\",  \"APELLIDO2\", \"CORREO\", \"TELEFONO\", \"DIRECCION\")"
					+ " VALUES (?,?,?,?,?,?,?) ");
			
			con = this.getConexion();
			ps = con.prepareStatement(sb.toString());
			ps.setString(1, s.getNif());
			ps.setString(2, s.getNombre());
			ps.setString(3, s.getApellido1());
			ps.setString(4, s.getApellido2());
			ps.setString(5, s.getCorreo());
			ps.setString(6, s.getTelefono());
			ps.setString(7, s.getDireccion());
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

	@Override
	public boolean modificarSocio(Socio s) throws Exception {
		boolean ok = false;
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			StringBuilder sb = new StringBuilder("UPDATE public.\"SOCIOS\" set \"NIF\"= ?, \"NOMBRE\" = ?, \"APELLIDO1\" = ?, \"APELLIDO2\" = ?, "
					+ "\"CORREO\" = ?, \"TELEFONO\" = ?, \"DIRECCION\" = ? WHERE \"NIF\" = ?");
			con = this.getConexion();
			ps = con.prepareStatement(sb.toString());
			ps.setString(1, s.getNif());
			ps.setString(2, s.getNombre());
			ps.setString(3, s.getApellido1());
			ps.setString(4, s.getApellido2());
			ps.setString(5, s.getCorreo());
			ps.setString(6, s.getTelefono());
			ps.setString(7, s.getDireccion());
			ps.setString(8, s.getNif());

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

	@Override
	public boolean borrarSocio(String nifSocio) throws Exception {
		boolean ok = false;
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			StringBuilder sb = new StringBuilder("DELETE FROM public.\"SOCIOS\" WHERE \"NIF\"= ?");
			con = this.getConexion();
			ps = con.prepareStatement(sb.toString());
			ps.setString(1, nifSocio);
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

	@Override
	public List<Socio> buscarSocios(String nombre, String apellido1, String apellido2) throws Exception {
		Connection con = null;
		ResultSet rs = null;
		List<Socio> listaSocios = new ArrayList<>();
		try {

			//procesamos los argumentos:
			StringBuilder sb = new StringBuilder("Select * from public.\"SOCIOS\" WHERE upper(\"NOMBRE\") LIKE upper(?)");
			
			Optional<String> opt = Optional.ofNullable(apellido1);
			Optional<String> opt2 = Optional.ofNullable(apellido2);
			
			opt.ifPresent(ape1 -> sb.append(" AND upper(\"APELLIDO1\") LIKE UPPER(?)"));
			opt2.ifPresent(ape2 -> sb.append(" AND upper(\"APELLIDO2\") LIKE UPPER(?)"));
			
			sb.append(" ORDER BY \"NOMBRE\", \"APELLIDO1\", \"APELLIDO2\"");
			
			con = this.getConexion();
			PreparedStatement ps = con.prepareStatement(sb.toString());
			ps.setString(1, "%"+nombre+"%");
			
			opt.ifPresent(ape1 -> {
				try {
					ps.setString(2, "%"+ape1+"%");
				} catch (SQLException e) {
					log.error("Error añadiendo parámetro: "+e.getMessage(), e);
				}
			});
			
			opt2.ifPresent(ape2 -> {
				try {
					ps.setString(3, "%"+ape2+"%");
				} catch (SQLException e) {
					log.error("Error añadiendo parámetro: "+e.getMessage(), e);
				}
			});
			
			rs = ps.executeQuery();
			while(rs.next()) {
				Socio s = new Socio();
				s.setNif(rs.getString(1));
				s.setNombre(rs.getString(2));
				s.setApellido1(rs.getString(3));
				s.setApellido2(rs.getString(4));
				s.setCorreo(rs.getString(5));
				s.setTelefono(rs.getString(6));
				s.setDireccion(rs.getString(7));
				listaSocios.add(s);
			}
			
			ps.close();
			return listaSocios;
			
		}catch (ConexionBDException ce) {
			throw ce;
		}catch (Exception e) {
			throw e;
		}finally {
			if(con != null) {
				if(!con.isClosed()) {
					con.close();
				}
			}
			
			if(rs != null) {
				if(!rs.isClosed()) {
					rs.close();
				}
			}
		}
	}
	
	@Override
	public boolean marcarMesPagado(int idMes) throws Exception {
		boolean ok = false;
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			StringBuilder sb = new StringBuilder("UPDATE public.\"HISTORIAL_PAGOS\" set \"PAGADO\"= 'S' WHERE \"ID\" = ?");
			con = this.getConexion();
			ps = con.prepareStatement(sb.toString());
			ps.setInt(1, idMes);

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
