package com.app.ecom_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.ecom_application.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
