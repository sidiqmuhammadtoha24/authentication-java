package com.demo.authentication.repository;

import com.demo.authentication.entity.UserEntity;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository {
    private final JdbcClient jdbcClient;

    public UserRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    //INSERT
    public void add(UserEntity user){
        jdbcClient.sql("INSERT INTO authentication.user (name,email,password) VALUES (:name, :email, :password)")
                .param("name", user.getName())
                .param("email", user.getEmail())
                .param("password", user.getPassword())
                .update();
    }

   //SELECT BY EMAIL
   public Optional<UserEntity> findByEmail(String email){
       return jdbcClient.sql("SELECT * FROM authentication.user WHERE email = :email")
                .param("email", email)
                .query(UserEntity.class)
                .optional();
   }
}
