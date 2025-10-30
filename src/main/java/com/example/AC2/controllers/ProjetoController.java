package com.example.AC2.controllers;

import com.example.AC2.dtos.DadosProjetosDTO;
import com.example.AC2.dtos.ProjetoDTO;
import com.example.AC2.services.ProjetoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projeto")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class ProjetoController {

    private ProjetoService projetoService;

    @PostMapping
    public void adicionar(@RequestBody ProjetoDTO projetoDTO) {
        projetoService.adicionar(projetoDTO);
    }

    @GetMapping
    public List<DadosProjetosDTO> listarTodos() {
        return projetoService.listarTodos();
    }

    @GetMapping("/{id}")
    public DadosProjetosDTO buscarProjetoPorId(@PathVariable Integer id) {
        return projetoService.buscarProjetoPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable Integer id, @RequestBody ProjetoDTO projetoDTO) {
        projetoService.atualizar(id, projetoDTO);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        projetoService.deletar(id);
    }

    @PostMapping("/{idProjeto}/vincular/{idFuncionario}")
    public void vincularFuncionario(@PathVariable Integer idProjeto, @PathVariable Integer idFuncionario) {
        projetoService.vincularFuncionario(idProjeto, idFuncionario);
    }
}
