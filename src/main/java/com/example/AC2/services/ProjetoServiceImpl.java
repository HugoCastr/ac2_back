package com.example.AC2.services;

import com.example.AC2.dtos.*;
import com.example.AC2.models.Funcionario;
import com.example.AC2.models.Projeto;
import com.example.AC2.repositores.FuncionarioRepository;
import com.example.AC2.repositores.ProjetoRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProjetoServiceImpl implements ProjetoService{
    private ProjetoRepository projetoRepository;
    private FuncionarioRepository funcionarioRepository;

    @Override
    @Transactional
    public void adicionar(ProjetoDTO projetoDTO) {
        Projeto projeto = Projeto.builder()
                .descricao(projetoDTO.getDescricao())
                .dataInicio(projetoDTO.getDataInicio())
                .dataFim(projetoDTO.getDataFim())
                .build();
        projetoRepository.save(projeto);
    }

    @Override
    public DadosProjetosDTO buscarProjetoPorId(Integer id) {
        Projeto projeto = projetoRepository.findByIdWithFuncionarios(id)
                .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

        List<FuncionarioDTO> funcionarios = projeto.getFuncionarios() == null ? List.of()
                : projeto.getFuncionarios().stream().map(f -> {
            FuncionarioDTO dto = new FuncionarioDTO();
            dto.setId(f.getId());
            dto.setNome(f.getNome());
            return dto;
        }).collect(Collectors.toList());

        return DadosProjetosDTO.builder()
                .id(projeto.getId())
                .descricao(projeto.getDescricao())
                .dataInicio(projeto.getDataInicio())
                .dataFim(projeto.getDataFim())
                .funcionarios(funcionarios)
                .build();
    }

    @Override
    public List<DadosProjetosDTO> listarTodos() {
        List<Projeto> projetos = projetoRepository.findAll();

        return projetos.stream()
                .map(projeto -> {
                    List<FuncionarioDTO> funcionarios = projeto.getFuncionarios() == null ? List.of()
                            : projeto.getFuncionarios().stream().map(f -> {
                        FuncionarioDTO dto = new FuncionarioDTO();
                        dto.setId(f.getId());
                        dto.setNome(f.getNome());
                        return dto;
                    }).collect(Collectors.toList());

                    return DadosProjetosDTO.builder()
                            .id(projeto.getId())
                            .descricao(projeto.getDescricao())
                            .dataInicio(projeto.getDataInicio())
                            .dataFim(projeto.getDataFim())
                            .funcionarios(funcionarios)
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {
        Projeto projeto = projetoRepository.findById(idProjeto)
                .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        if (projeto.getFuncionarios() == null) {
            projeto.setFuncionarios(new java.util.ArrayList<>());
        }

        if (!projeto.getFuncionarios().contains(funcionario)) {
            projeto.getFuncionarios().add(funcionario);
        }

        if (funcionario.getProjetos() == null) {
            funcionario.setProjetos(new java.util.ArrayList<>());
        }

        if (!funcionario.getProjetos().contains(projeto)) {
            funcionario.getProjetos().add(projeto);
        }

        projetoRepository.save(projeto);
        funcionarioRepository.save(funcionario);
    }

    @Override
    @Transactional
    public void atualizar(Integer id, ProjetoDTO projetoDTO) {

        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

        // 2. Atualiza os campos
        projeto.setDescricao(projetoDTO.getDescricao());
        projeto.setDataInicio(projetoDTO.getDataInicio());
        projeto.setDataFim(projetoDTO.getDataFim());

        projetoRepository.save(projeto);
    }


    @Override
    @Transactional
    public void deletar(Integer id) {

        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

        if (projeto.getFuncionarios() != null && !projeto.getFuncionarios().isEmpty()) {
            List<Funcionario> funcionariosAssociados = List.copyOf(projeto.getFuncionarios());

            for (Funcionario funcionario : funcionariosAssociados) {
                funcionario.getProjetos().remove(projeto);
            }
            projeto.getFuncionarios().clear();

            projetoRepository.delete(projeto);
        }
    }
}
