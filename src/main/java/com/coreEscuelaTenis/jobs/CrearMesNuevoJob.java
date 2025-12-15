package com.coreEscuelaTenis.jobs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.coreEscuelaTenis.models.Pagos;
import com.coreEscuelaTenis.models.Socio;
import com.coreEscuelaTenis.service.SocioService;

@Component
public class CrearMesNuevoJob implements Job{
	
	Logger log = LoggerFactory.getLogger(CrearMesNuevoJob.class);
	
    @Autowired
    private SocioService socioService;

    public void execute(JobExecutionContext context) throws JobExecutionException {
        try {
			
        	List<Pagos> listaPagos = new ArrayList<>();
        	List<Socio> listaSocios = socioService.obtenerTodosSocios();
        	
        	for(Socio s : listaSocios) {
        		Pagos nuevoMesNoPagado = new Pagos();
        		nuevoMesNoPagado.setNif(s.getNif());
        		nuevoMesNoPagado.setMes(new Date());
        		nuevoMesNoPagado.setPagado("N");
        		listaPagos.add(nuevoMesNoPagado);
        	}
        	
        	socioService.addNewMesNoPagado(listaPagos);
        	
		} catch (Exception e) {
			log.error("Error en la ejecucion del job de crear nuevo mes no pagado para los socios: "+e.getMessage(), e);
		}
    }

}
