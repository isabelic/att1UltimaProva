package com.example.PrimerioExercicioProva.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "documento")

public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(nullable = false)
    private String numero;


    private String tipo;

    @OneToOne(mappedBy = "documento")
    private Pessoa pessoa;

    public Documento(String numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }

}