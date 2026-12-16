package com.examen.libreria.controller;

import com.examen.libreria.entities.Autor;
import com.examen.libreria.entities.Libro;
import com.examen.libreria.repository.LibroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private LibroRepository libroRepository;

    public LibroController(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }
    // todos los libros
    @GetMapping("/all")
    public ResponseEntity<Object> findAll(){
        return ResponseEntity.ok(libroRepository.findAll());
    }
    //libro por id
    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id){
        Optional<Libro> libro = libroRepository.findById(id);

        if(libro.isPresent()){
            return ResponseEntity.ok(libro.get());
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/titulo-like")
    public ResponseEntity<Object> findLibrosByTituloLike(String titulo){
        List<Libro> libros=libroRepository.findByTituloContainingIgnoreCaseOrderByAnioPublicacionAsc(titulo);
        if (libros.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }else  {
            return ResponseEntity.ok(libros);
        }
    }

    @GetMapping("/mas-antiguo")
    public ResponseEntity<Object> findMasAntiguo(){
        Libro libro=libroRepository.findFirstByOrderByAnioPublicacionAsc();
        if (libro!=null){
            return ResponseEntity.ok(libro);
        }else  {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }
    }
}
