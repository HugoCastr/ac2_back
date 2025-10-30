package com.example.AC2.controllers;

import com.example.AC2.dtos.DadosProjetosDTO;
import com.example.AC2.dtos.FuncionarioDTO;
import com.example.AC2.services.FuncionarioService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionario")
@AllArgsConstructor
public class FuncionarioController {
    private FuncionarioService funcionarioService;


    @PostMapping
    public void adicionar(@RequestBody FuncionarioDTO funcionarioDTO) {
        funcionarioService.adicionar(funcionarioDTO);
    }


    @GetMapping
    public List<FuncionarioDTO> listarTodos() {
        return funcionarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public FuncionarioDTO buscarFuncionarioPorId(@PathVariable Integer id) {
        return funcionarioService.buscarFuncionarioPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable Integer id, @RequestBody FuncionarioDTO funcionarioDTO) {
        funcionarioService.atualizar(id, funcionarioDTO);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        funcionarioService.deletar(id);
    }

    @GetMapping("/{id}/projetos")
    public List<DadosProjetosDTO> buscarProjetosDoFuncionario(@PathVariable Integer id) {
        // O nome do método no service continua o mesmo que você criou:
        return funcionarioService.buscarProjetos(id);
    }
}
