package com.example.PrimerioExercicioProva.exception;

public class DocumentoJaExisteException extends RuntimeException{
    public DocumentoJaExisteException(){
        super("Documento inválido");
    }
}
