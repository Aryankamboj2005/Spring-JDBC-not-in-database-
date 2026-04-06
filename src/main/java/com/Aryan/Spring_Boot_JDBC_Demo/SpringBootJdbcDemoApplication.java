package com.Aryan.Spring_Boot_JDBC_Demo;

import com.Aryan.Spring_Boot_JDBC_Demo.component.Alien;
import com.Aryan.Spring_Boot_JDBC_Demo.repo.AlienRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootJdbcDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootJdbcDemoApplication.class, args);
		Alien alien = (Alien) context.getBean(Alien.class);
		alien.setAge(12);
		alien.setId(1);
		alien.setName("Aryan");

		AlienRepo repo = context.getBean(AlienRepo.class);
		repo.saveAlien(alien);
		System.out.println(repo.findAlien());



	}

}
