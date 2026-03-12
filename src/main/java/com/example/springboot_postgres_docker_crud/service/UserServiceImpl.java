package com.example.springboot_postgres_docker_crud.service;


import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;


import com.example.springboot_postgres_docker_crud.entity.User;
import com.example.springboot_postgres_docker_crud.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User saveUser(User user){
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow();
    }

    @Override
    public User updateUser(Long id,User user){

        User existing=userRepository.findById(id).orElseThrow();

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setCity(user.getCity());

        return userRepository.save(existing);

    }

    @Override
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

}