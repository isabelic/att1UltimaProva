package com.example.PrimerioExercicioProva.exception;

public class UsuarioJaCadastradoException extends RuntimeException {
    public UsuarioJaCadastradoException(){
    super("Usuario inválido");
    }
}
