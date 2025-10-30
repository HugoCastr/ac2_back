package com.example.AC2.controllers;

import com.example.AC2.dtos.DadosSetorDTO;
import com.example.AC2.dtos.SetorDTO;
import com.example.AC2.services.SetorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/setor")
@AllArgsConstructor
public class SetorController {

    private SetorService setorService;

    @PostMapping
    public void adicionar(@RequestBody SetorDTO setorDTO) {
        setorService.adicionar(setorDTO);
    }

    @GetMapping
    public List<DadosSetorDTO> listarTodos() {
        return setorService.listarTodos();
    }

    @GetMapping("/{id}")
    public DadosSetorDTO buscarSetorPorId(@PathVariable Integer id) {
        return setorService.buscarSetorPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable Integer id, @RequestBody SetorDTO setorDTO) {
        setorService.atualizar(id, setorDTO);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        setorService.deletar(id);
    }


}
