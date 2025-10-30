package com.example.AC2.services;

import com.example.AC2.dtos.DadosProjetosDTO;
import com.example.AC2.dtos.ProjetoDTO;

import java.util.List;

public interface ProjetoService {
    void adicionar(ProjetoDTO projetoDTO);

    DadosProjetosDTO buscarProjetoPorId(Integer id);

    void vincularFuncionario(Integer idProjeto, Integer idFuncionario);

    List<DadosProjetosDTO> listarTodos();

    void atualizar(Integer id, ProjetoDTO projetoDTO);

    void deletar(Integer id);
}
