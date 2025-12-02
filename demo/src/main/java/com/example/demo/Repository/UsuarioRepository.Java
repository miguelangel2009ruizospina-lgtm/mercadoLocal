package com.example.demo.Model;

import org.springFramework.data.jpa.repository.JpaRepository;
import org.springFramework.stereotupe.Repository;

import com.example.demo.Model.User;

Repository
public interface userRepsitory extends JpaRepositroy<User, Long> {
    
}