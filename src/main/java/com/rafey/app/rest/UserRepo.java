package com.rafey.app.rest;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface UserRepo  extends JpaRepository<User, Long> {

    @Query("SELECT c FROM User c")
    List<User> getAllUsers();

    @Query("select c FROM User c WHERE c.age > :realAge ")
    List<User> getSpecificUsers(@Param("realAge") int age);

}
