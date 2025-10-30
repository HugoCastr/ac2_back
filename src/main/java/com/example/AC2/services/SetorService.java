package com.example.AC2.services;

import com.example.AC2.dtos.DadosSetorDTO;
import com.example.AC2.dtos.SetorDTO;

import java.util.List;

public interface SetorService {
    void adicionar(SetorDTO setorDTO);

    DadosSetorDTO buscarSetorPorId(Integer idSetor);

    List<DadosSetorDTO> listarTodos();

    void atualizar(Integer id, SetorDTO setorDTO);

    void deletar(Integer id);

}
