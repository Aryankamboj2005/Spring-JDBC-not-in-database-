package com.Aryan.Spring_Boot_JDBC_Demo.repo;

import com.Aryan.Spring_Boot_JDBC_Demo.component.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Repository // as it is a part of the reposotory so we use the reposotory
public class AlienRepo {
    private JdbcTemplate template; // needed to comnecgt data base

    public JdbcTemplate getTemplate() {
        return template;
    }
@Autowired
    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    public void saveAlien(Alien alien){
        String sql = "insert into alien(id,name,age) values (?,?,?)";
        template.update(sql,alien.getId(),alien.getName(),alien.getAge());

     System.out.println("added");
        // added
    }
    public List<Alien> findAlien(){
        return new ArrayList<Alien>();
    }
}
