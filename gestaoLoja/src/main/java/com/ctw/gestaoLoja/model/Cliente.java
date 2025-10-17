package com.ctw.gestaoLoja.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table (name = "Cliente")
public class Cliente {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(unique = true,length = 100)
    private String email;

    @Column(nullable = false, unique = false,length = 20)
    private String telefone;

    @Column(nullable = false,unique = true)
    private String cpf;
}
