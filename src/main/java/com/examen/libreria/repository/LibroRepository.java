package com.examen.libreria.repository;

import com.examen.libreria.entities.Autor;
import com.examen.libreria.entities.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro,Long> {
    //libro que contenga cadena de texto
    public List<Libro> findByTituloContainingIgnoreCaseOrderByAnioPublicacionAsc(String titulo);

    //libro mas antiguo
    public Libro findFirstByOrderByAnioPublicacionAsc();
}
