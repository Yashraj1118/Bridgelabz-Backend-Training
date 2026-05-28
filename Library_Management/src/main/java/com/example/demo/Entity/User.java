package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @SequenceGenerator(
            name = "", initialValue = 1000)
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;


    @Column(unique = true,nullable = false)
    private String name;

    @Column(unique = true,nullable = false)
    private String email;
}