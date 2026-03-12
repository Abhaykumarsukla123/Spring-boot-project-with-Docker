package com.example.springboot_postgres_docker_crud.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_postgres_docker_crud.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

}