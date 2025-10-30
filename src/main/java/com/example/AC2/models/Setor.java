package com.example.AC2.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setor")
@Entity
@Builder
public class Setor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200, nullable = false)
    private String nome;

    @OneToMany(mappedBy = "setor")
    @ToString.Exclude
    private List<Funcionario> funcionarios;

    public Setor(String nome) {

    }
}
