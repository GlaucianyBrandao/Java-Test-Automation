package com.example.aula_teste_05_08.models;

//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//@Entity(name = "users")
public class User {
//    @Id
    private Long id;

    private String name;
    private String email;
}
