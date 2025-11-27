package com.example.PrimerioExercicioProva.exception;

public class PessoaNaoExisteException extends RuntimeException{
    public PessoaNaoExisteException(){
        super("Pessoa não existe no sistema");
    }
}
