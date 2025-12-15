package com.coreEscuelaTenis.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.coreEscuelaTenis.exceptions.ConexionBDException;
import com.coreEscuelaTenis.models.Pagos;

@Repository
public class PagosRepositoryImpl implements PagosRepository {
	
	private Logger log = LoggerFactory.getLogger(PagosRepositoryImpl.class); 
	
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
	public void addMesesNoPagados(List<Pagos> listaPagos) throws Exception {
		
		Connection con = getConexion();
		PreparedStatement ps = null;
		
		try {
			ps = con.prepareStatement("INSERT INTO PUBLIC.\"HISTORIAL_PAGOS\" (\"NIF\", \"MES\", \"PAGADO\") VALUES (?,?,?)");
			
			for(Pagos p : listaPagos) {
				ps.setString(1, p.getNif());
				ps.setTimestamp(2, new Timestamp(p.getMes().getTime()));
				ps.setString(3, "N");
				ps.execute();
			}
			
			ps.close();
			
		}catch (Exception e) {
			log.error("Error interno al crear nuevo mes no pagado para algún socio: "+e.getMessage(), e);
			throw e;
		}finally {
			if(con != null && !con.isClosed()) {
				con.close();
			}
		}
		
	}

}
