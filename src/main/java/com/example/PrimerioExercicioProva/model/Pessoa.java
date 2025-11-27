package com.example.PrimerioExercicioProva.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "pessoa")
@AllArgsConstructor
@NoArgsConstructor
public class Pessoa {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "documento_id", unique = true)
    private Documento documento;

    public Pessoa(String nome) {
        this.nome = nome;

    }


}
