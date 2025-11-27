package com.example.PrimerioExercicioProva.controller;


import com.example.PrimerioExercicioProva.dto.PessoaRequisicaoDTO;
import com.example.PrimerioExercicioProva.dto.PessoaRespostaDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.PrimerioExercicioProva.service.PessoaService;

@RestController
@RequestMapping("/pessoas")
@AllArgsConstructor
public class PessoaController {

    private final PessoaService pessoaService;


    @PostMapping
    public ResponseEntity<PessoaRespostaDTO> criarPessoa(
        @RequestBody PessoaRequisicaoDTO pessoaRequisicaoDTO
 ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pessoaService.criarPessoa(pessoaRequisicaoDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaRespostaDTO> buscarPessoaPorId(
            @PathVariable Long id
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.buscarPessoaPorId(id));
    }

}
