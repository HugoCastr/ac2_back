package com.example.AC2;

import com.example.AC2.models.Funcionario;
import com.example.AC2.models.Projeto;
import com.example.AC2.models.Setor;
import com.example.AC2.repositores.FuncionarioRepository;
import com.example.AC2.repositores.ProjetoRepository;
import com.example.AC2.repositores.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.ArrayList;

@SpringBootApplication
public class Ac2Application {
    @Bean
    public CommandLineRunner init(@Autowired FuncionarioRepository funcionarioRepository, @Autowired ProjetoRepository projetoRepository, @Autowired SetorRepository setorRepository) {
        return args -> {
            Setor s1 = setorRepository.save(Setor.builder().nome("Financeiro").build());
            Setor s2 = setorRepository.save(Setor.builder().nome("Marketing").build());


            Funcionario f1 = Funcionario.builder().nome("Ana Costa").setor(s1).build();
            Funcionario f2 = Funcionario.builder().nome("Bruno Fernandes").setor(s1).build();
            Funcionario f3 = Funcionario.builder().nome("Carla Dias").setor(s2).build();

            f1 = funcionarioRepository.save(f1);
            f2 = funcionarioRepository.save(f2);
            f3 = funcionarioRepository.save(f3);

            Projeto p1 = Projeto.builder().descricao("Auditoria Anual").dataInicio(LocalDate.now().plusDays(5))
                    .dataFim(LocalDate.now().plusDays(45)).build();

            Projeto p2 = Projeto.builder().descricao("Campanha de Fim de Ano").dataInicio(LocalDate.now().plusDays(15))
                    .dataFim(LocalDate.now().plusDays(90)).build();

            p1.setFuncionarios(new ArrayList<>());
            p1.getFuncionarios().add(f1);
            p1.getFuncionarios().add(f2);

            p2.setFuncionarios(new ArrayList<>());
            p2.getFuncionarios().add(f2);
            p2.getFuncionarios().add(f3);

            p1 = projetoRepository.save(p1);
            p2 = projetoRepository.save(p2);


            f1.setProjetos(new ArrayList<>());
            f1.getProjetos().add(p1);
            funcionarioRepository.save(f1);

            f2.setProjetos(new ArrayList<>());
            f2.getProjetos().add(p1);
            f2.getProjetos().add(p2);
            funcionarioRepository.save(f2);

            f3.setProjetos(new ArrayList<>());
            f3.getProjetos().add(p2);
            funcionarioRepository.save(f3);

            System.out.println("Setores:");
            setorRepository.findAll().forEach(System.out::println);

            System.out.println("Funcionários:");
            funcionarioRepository.findAll().forEach(System.out::println);

            System.out.println("Projetos com início nos próximos 20 dias:");
            projetoRepository.findByDataInicioBetween(LocalDate.now().minusDays(1), LocalDate.now().plusDays(20))
                    .forEach(System.out::println);
        };


    }

	public static void main(String[] args) {
		SpringApplication.run(Ac2Application.class, args);
	}

}
