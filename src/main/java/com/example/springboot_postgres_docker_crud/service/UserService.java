package com.example.springboot_postgres_docker_crud.service;


import java.util.List;


import com.example.springboot_postgres_docker_crud.entity.User;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id,User user);

    void deleteUser(Long id);

}