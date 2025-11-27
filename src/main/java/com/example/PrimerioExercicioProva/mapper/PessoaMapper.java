package com.example.PrimerioExercicioProva.mapper;

import com.example.PrimerioExercicioProva.dto.DocumentoRespostaDTO;
import com.example.PrimerioExercicioProva.dto.PessoaRequisicaoDTO;
import com.example.PrimerioExercicioProva.dto.PessoaRespostaDTO;
import com.example.PrimerioExercicioProva.model.Pessoa;
import org.springframework.stereotype.Component;

@Component
public class PessoaMapper {

   public Pessoa toEntity(PessoaRequisicaoDTO requisicaoDTO){
       return new Pessoa(
               requisicaoDTO.nome()
       );
   }

   public PessoaRespostaDTO toResponse(Pessoa pessoa){
       DocumentoRespostaDTO documentoRespostaDTO= new DocumentoRespostaDTO(pessoa.getDocumento().getNumero()
       ,pessoa.getDocumento().getTipo());
       return new PessoaRespostaDTO(pessoa.getNome(),
               documentoRespostaDTO);
   }


}