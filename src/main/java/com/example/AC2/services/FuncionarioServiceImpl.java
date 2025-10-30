package com.example.AC2.services;

import com.example.AC2.dtos.DadosProjetosDTO;
import com.example.AC2.dtos.FuncionarioDTO;
import com.example.AC2.dtos.RegraNegocioException;
import com.example.AC2.models.Funcionario;
import com.example.AC2.models.Projeto;
import com.example.AC2.repositores.FuncionarioRepository;
import com.example.AC2.repositores.SetorRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class FuncionarioServiceImpl implements FuncionarioService{
    private FuncionarioRepository funcionarioRepository;
    private SetorRepository setorRepository;
    private ProjetoService projetoService;

    @Override
    @Transactional
    public void adicionar(FuncionarioDTO funcionarioDTO) {
        Funcionario funcionario = Funcionario.builder().nome(funcionarioDTO.getNome()).build();
        funcionarioRepository.save(funcionario);
    }

    @Override
    public List<DadosProjetosDTO> buscarProjetos(Integer idFuncionario) {
        if (!funcionarioRepository.existsById(idFuncionario)) {
            throw new RegraNegocioException("Funcionário não encontrado");
        }

        return funcionarioRepository.findProjetosByFuncionarioId(idFuncionario)
                .stream()
                .map(p -> {
                    return DadosProjetosDTO.builder()
                            .id(p.getId())
                            .descricao(p.getDescricao())
                            .dataInicio(p.getDataInicio())
                            .dataFim(p.getDataFim())
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<FuncionarioDTO> listarTodos() {
        return funcionarioRepository.findAll().stream()
                .map(funcionario -> {
                    FuncionarioDTO dto = new FuncionarioDTO();
                    dto.setId(funcionario.getId());
                    dto.setNome(funcionario.getNome());
                    return dto;
                })
                .collect(Collectors.toList());
    }


    @Override
    public FuncionarioDTO buscarFuncionarioPorId(Integer id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setId(funcionario.getId());
        dto.setNome(funcionario.getNome());
        return dto;
    }


    @Override
    @Transactional
    public void atualizar(Integer id, FuncionarioDTO funcionarioDTO) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        funcionario.setNome(funcionarioDTO.getNome());
        funcionarioRepository.save(funcionario);
    }


    @Override
    @Transactional
    public void deletar(Integer id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        if (funcionario.getProjetos() != null && !funcionario.getProjetos().isEmpty()) {
            List<Projeto> projetosAssociados = List.copyOf(funcionario.getProjetos());

            for (Projeto projeto : projetosAssociados) {
                projeto.getFuncionarios().remove(funcionario);

            }
            funcionario.getProjetos().clear();
        }
    }
}