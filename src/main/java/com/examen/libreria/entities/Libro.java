package com.examen.libreria.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private Integer anioPublicacion;

    // Owner de la relación ManyToOne (genera FK autor_id)
    @ManyToOne
    private Autor autor;
}
