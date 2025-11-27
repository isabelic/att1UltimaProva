package com.example.PrimerioExercicioProva.mapper;

import com.example.PrimerioExercicioProva.dto.DocumentoRequisicaoDTO;
import com.example.PrimerioExercicioProva.model.Documento;
import org.springframework.stereotype.Component;

@Component
public class DocumentoMapper {
   public Documento toEntity(DocumentoRequisicaoDTO documentoRequisicaoDTO){
       return new Documento(documentoRequisicaoDTO.numero(),
               documentoRequisicaoDTO.tipo());
   }


}

