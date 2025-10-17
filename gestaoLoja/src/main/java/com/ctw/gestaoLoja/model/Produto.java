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
@Table (name = "")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true, length = 100)
    private String nome;

    @Column (nullable = false,unique = true, length = 100)
    private String descricao;

    @Lob
    private double preco;

    @Column (nullable = false, unique = true, length = 100)
    private int quantidade;
}