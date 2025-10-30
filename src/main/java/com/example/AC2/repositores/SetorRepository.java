package com.example.AC2.repositores;

import com.example.AC2.models.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SetorRepository extends JpaRepository<Setor, Integer> {
    @Query("select distinct s from Setor s left join fetch s.funcionarios")
    List<Setor> findAllWithFuncionarios();

    @Query("select distinct s from Setor s left join fetch s.funcionarios where s.id = :id")
    Optional<Setor> findByIdWithFuncionarios(@Param("id") Integer id);
}
