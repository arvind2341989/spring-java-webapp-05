package com.codegnan.app.springjavawebapp05;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.LocalSessionFactoryBuilder;

@Configuration
public class HibernateConfiguration {
	private DataSource dataSource;
	
	@Autowired
	public HibernateConfiguration(DataSource dataSource) {
		this.dataSource = dataSource;
	}
	
	@Bean
	public SessionFactory sessionFactory() {
		LocalSessionFactoryBuilder localSessionFactoryBuilder = new LocalSessionFactoryBuilder(dataSource);
		localSessionFactoryBuilder.scanPackages("com.codegnan.app.springjavawebapp05.entity");
				
		return localSessionFactoryBuilder.buildSessionFactory();
	}
}