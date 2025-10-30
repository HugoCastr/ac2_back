package com.example.AC2.services;

import com.example.AC2.dtos.*;
import com.example.AC2.models.Funcionario;
import com.example.AC2.models.Setor;
import com.example.AC2.repositores.SetorRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class SetorServiceImpl implements SetorService{
    private SetorRepository setorRepository;

    @Override
    @Transactional
    public void adicionar(SetorDTO setorDTO) {
        Setor s = Setor.builder().nome(setorDTO.getNome()).build();
        setorRepository.save(s);
    }

    @Override
    public DadosSetorDTO buscarSetorPorId(Integer id) {
        Setor s = setorRepository.findByIdWithFuncionarios(id)
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));

        return DadosSetorDTO.builder()
                .id(s.getId())
                .nome(s.getNome())
                .funcionarios(s.getFuncionarios() == null ? java.util.List.of()
                        : s.getFuncionarios().stream().map(f -> new FuncionarioDTO(f.getId(), f.getNome()))
                        .collect(Collectors.toList()))
                .build();
    }

    @Override
    public List<DadosSetorDTO> listarTodos() {
        return setorRepository.findAll().stream()
                .map(s -> {
                    return DadosSetorDTO.builder()
                            .id(s.getId())
                            .nome(s.getNome())
                            // Deixando a lista de funcionários vazia para performance
                            .funcionarios(java.util.List.of())
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void atualizar(Integer id, SetorDTO setorDTO) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));

        setor.setNome(setorDTO.getNome());
        setorRepository.save(setor);
    }


    @Override
    @Transactional
    public void deletar(Integer id) {
        Setor setor = setorRepository.findByIdWithFuncionarios(id)
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));
        if (setor.getFuncionarios() != null && !setor.getFuncionarios().isEmpty()) {
            for (Funcionario funcionario : setor.getFuncionarios()) {
                funcionario.setSetor(null);
            }
            setor.getFuncionarios().clear();
        }

        setorRepository.delete(setor);
    }
}
