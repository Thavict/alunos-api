package com.example.alunos_api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    
    private List<Aluno> listaAlunos = new ArrayList<>();

    
    @GetMapping
    public ResponseEntity<List<Aluno>> listarAlunos() {
        return ResponseEntity.ok(listaAlunos);
    }


    @PostMapping
    public ResponseEntity<String> criarAluno(@RequestBody Aluno novoAluno) {

        if (novoAluno.getNome() == null || novoAluno.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Erro: o nome não pode ser vazio.");
        }

        if (novoAluno.getEmail() == null || !novoAluno.getEmail().contains("@")) {
            return ResponseEntity.badRequest().body("Erro: o email deve conter o caractere @.");
        }

        
        for (Aluno aluno : listaAlunos) {
            if (aluno.getRa().equals(novoAluno.getRa())) {
                return ResponseEntity.badRequest().body("Erro: já existe um aluno com esse RA.");
            }
        }

        listaAlunos.add(novoAluno);
        return ResponseEntity.status(HttpStatus.CREATED).body("Aluno criado com sucesso!");
    }

    
    @PutMapping("/{ra}")
    public ResponseEntity<String> atualizarAluno(@PathVariable String ra, @RequestBody Aluno dadosAtualizados) {

        if (dadosAtualizados.getNome() == null || dadosAtualizados.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Erro: o nome não pode ser vazio.");
        }

        if (dadosAtualizados.getEmail() == null || !dadosAtualizados.getEmail().contains("@")) {
            return ResponseEntity.badRequest().body("Erro: o email deve conter o caractere @.");
        }

        for (Aluno aluno : listaAlunos) {
            if (aluno.getRa().equals(ra)) {
                aluno.setNome(dadosAtualizados.getNome());
                aluno.setEmail(dadosAtualizados.getEmail());
                return ResponseEntity.ok("Aluno atualizado com sucesso!");
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: aluno com RA " + ra + " não encontrado.");
    }


    @DeleteMapping("/{ra}")
    public ResponseEntity<String> removerAluno(@PathVariable String ra) {

        for (Aluno aluno : listaAlunos) {
            if (aluno.getRa().equals(ra)) {
                listaAlunos.remove(aluno);
                return ResponseEntity.ok("Aluno removido com sucesso!");
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: aluno com RA " + ra + " não encontrado.");
    }
}
