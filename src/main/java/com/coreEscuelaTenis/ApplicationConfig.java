package com.coreEscuelaTenis;

import javax.sql.DataSource;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.postgresql.ds.PGSimpleDataSource;
import org.quartz.JobDetail;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.provider.HibernateUtils;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.coreEscuelaTenis.jobs.CrearMesNuevoJob;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;

@Configuration	
//@EnableJpaRepositories
//@EnableTransactionManagement
public class ApplicationConfig {

//    ApplicationConfig(CoreEscuelaTenisApplication coreEscuelaTenisApplication, LocalContainerEntityManagerFactoryBean entityManagerFactory, DataSource dataSource) {
//        this.coreEscuelaTenisApplication = coreEscuelaTenisApplication;
//        this.dataSource = dataSource;
//    }
    
//	@Bean
//	public DataSource dataSource() {
//		return new PGSimpleDataSource();
//	}
//	
//	@Bean
//	public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
//	
//	  HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
//	  vendorAdapter.setGenerateDdl(true);
//	
//	  LocalContainerEntityManagerFactoryBean entityManagerFactory = new LocalContainerEntityManagerFactoryBean();
//	  entityManagerFactory.setJpaVendorAdapter(vendorAdapter);
//	  entityManagerFactory.setPackagesToScan("com.coreEscuelaTenis");
//	  entityManagerFactory.setDataSource(dataSource());
//	  return entityManagerFactory;
//	}
//	
//	@Bean
//	public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
//		
//		JpaTransactionManager txManager = new JpaTransactionManager();
//		txManager.setEntityManagerFactory(entityManagerFactory);
//		return txManager;
//	}
	
	
//	@PersistenceUnit
//	private EntityManagerFactory emf;
//	
//	@Bean
//	protected SessionFactory getSessionFactory() {
//	  return emf.unwrap(SessionFactory.class);
//	}
	
//	@Bean
//	public Session getSession() {
//		Session session = HibernateUti
//	}
	
	
	
	
	
	
}
