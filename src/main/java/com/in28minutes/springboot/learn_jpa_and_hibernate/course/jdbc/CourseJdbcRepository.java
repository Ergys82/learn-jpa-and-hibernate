package com.in28minutes.springboot.learn_jpa_and_hibernate.course.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.in28minutes.springboot.learn_jpa_and_hibernate.course.Course;

@Repository
public class CourseJdbcRepository {
	
	/*
	@Autowired
	private JdbcTemplate springJdbcTemplate;
	
	
	private static String INSERT_QUERY = 
			"""
				insert into course (id, name, author)
				values (1, 'Learn AWS', 'in28minutes')
			
			""";
			
	public void insert() {
		springJdbcTemplate.update(INSERT_QUERY);
	}*/
	
	
	@Autowired
	private JdbcTemplate springJdbcTemplate;
	
	private static String INSERT_QUERY = 
			"""
				insert into course (id, name, author)
				values (?, ?, ?)
			
			""";
	
	private static String DELETE_QUERY = 
			"""
				delete from course where id=?
			
			""";
	
	private static String SELECT_QUERY = 
			"""
				select * from course where id=?
			
			""";
			
	public void insert(Course course) {
		springJdbcTemplate.update(INSERT_QUERY, course.getId(), course.getName(), course.getAuthor());
	}
	
	
	public void deleteById (long id) {
		
		springJdbcTemplate.update(DELETE_QUERY, id);
	}
	
	public Course findById (long id) {
		
		return springJdbcTemplate.queryForObject(SELECT_QUERY, new BeanPropertyRowMapper<>(Course.class) , id);
		//Questa riga esegue una query SQL (contenuta in SELECT_QUERY), passando il valore id, e restituisce un oggetto Course 
		//popolato automaticamente con i dati letti dal database.
		//springJdbcTemplate.queryForObject(...)
		//queryForObject esegue la query SQL (SELECT_QUERY) e restituisce un solo oggetto (Course).
		//Questo metodo esegue una query e restituisce un solo oggetto (non una lista).
		//È fornito da Spring JDBC, ed è una scorciatoia comoda per leggere una riga dal database.
		//Mappa automaticamente i risultati della riga a un oggetto (es. Course, User, ecc.)
		//
		//new BeanPropertyRowMapper<>(Course.class)
		//serve a convertire la riga trovata nel database in un oggetto Java Course, abbinando i nomi delle colonne ai campi della classe.
		//È un mapper automatico: serve a dire a Spring come convertire una riga del database in un oggetto Java.
		//In questo caso, converte la riga trovata in un oggetto Course.
		//Funziona solo se i nomi delle colonne nel DB corrispondono ai nomi dei campi nella classe Course.
		//Esempio: se hai una colonna name, allora deve esistere un campo private String name; nella classe Course.
	}

}
