package com.example.springboot_postgres_docker_crud.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="company")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String city;

}