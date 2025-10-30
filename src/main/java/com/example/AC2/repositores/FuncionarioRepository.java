package com.example.AC2.repositores;

import com.example.AC2.models.Funcionario;
import com.example.AC2.models.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {
    @Query("select f.projetos from Funcionario f where f.id = :id")
    List<Projeto> findProjetosByFuncionarioId(@Param("id") Integer id);
}
