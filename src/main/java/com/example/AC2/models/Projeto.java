package com.example.AC2.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Projeto")
@Entity
@Builder
public class Projeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (length = 200, nullable = false)
    private String descricao;

    @Column (nullable = false)
    private LocalDate dataInicio;

    @Column (nullable = false)
    private LocalDate dataFim;

    @ManyToMany
    @JoinTable(
            name = "projeto_funcionario",
            joinColumns = @JoinColumn(name = "projeto_id"),
            inverseJoinColumns = @JoinColumn(name = "funcionario_id")
    )
    @ToString.Exclude
    private List<Funcionario> funcionarios;

    public Projeto(String descricao, LocalDate dataInicio, LocalDate dataFim) {

    }
}
