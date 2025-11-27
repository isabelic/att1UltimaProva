package com.example.PrimerioExercicioProva.service;

import com.example.PrimerioExercicioProva.dto.PessoaRequisicaoDTO;
import com.example.PrimerioExercicioProva.dto.PessoaRespostaDTO;
import com.example.PrimerioExercicioProva.exception.DocumentoJaExisteException;
import com.example.PrimerioExercicioProva.exception.PessoaNaoExisteException;
import com.example.PrimerioExercicioProva.exception.UsuarioJaCadastradoException;
import lombok.AllArgsConstructor;
import com.example.PrimerioExercicioProva.mapper.DocumentoMapper;
import com.example.PrimerioExercicioProva.mapper.PessoaMapper;
import com.example.PrimerioExercicioProva.model.Documento;
import com.example.PrimerioExercicioProva.model.Pessoa;
import org.springframework.stereotype.Service;
import com.example.PrimerioExercicioProva.repository.DocumentoRepository;
import com.example.PrimerioExercicioProva.repository.PessoaRepository;
@Service
@AllArgsConstructor
public class PessoaService {

    private final PessoaRepository pessoaRepository;
    private final DocumentoRepository documentoRepository;

    //private final PessoaMapper mapper;
    private final DocumentoMapper documentoMapper;
    private final PessoaMapper pessoaMapper;

    public PessoaRespostaDTO criarPessoa(PessoaRequisicaoDTO requisicaoDTO){
        if(documentoRepository.existsByNumero(requisicaoDTO.documentoRequisicaoDTO().numero())){
            throw  new DocumentoJaExisteException();
    }

        if(pessoaRepository.existsByNome(requisicaoDTO.nome())){
            throw new UsuarioJaCadastradoException();
        }


        Documento documento = documentoRepository.save(
                documentoMapper.toEntity(
                        requisicaoDTO.documentoRequisicaoDTO())
        );
        Pessoa pessoa = pessoaMapper.toEntity(requisicaoDTO);

        pessoa.setDocumento(documento);
        return pessoaMapper.toResponse(pessoaRepository.save(pessoa));

    }

    public PessoaRespostaDTO buscarPessoaPorId(Long id){
        return pessoaMapper.toResponse(pessoaRepository.findById(id)
                .orElseThrow(() -> new PessoaNaoExisteException()));
    }


}