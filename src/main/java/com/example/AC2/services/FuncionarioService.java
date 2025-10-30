package com.example.AC2.services;

import com.example.AC2.dtos.DadosProjetosDTO;
import com.example.AC2.dtos.FuncionarioDTO;

import java.util.List;

public interface FuncionarioService {
    void adicionar(FuncionarioDTO funcionarioDTO);

    List<DadosProjetosDTO> buscarProjetos(Integer idFuncionario);

    void deletar(Integer id);

    void atualizar(Integer id, FuncionarioDTO funcionarioDTO);

    FuncionarioDTO buscarFuncionarioPorId(Integer id);

    List<FuncionarioDTO> listarTodos();
}
