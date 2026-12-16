package com.examen.libreria.component;

import com.examen.libreria.entities.Autor;
import com.examen.libreria.entities.Genero;
import com.examen.libreria.entities.Libro;
import com.examen.libreria.repository.AutorRepository;
import com.examen.libreria.repository.GeneroRepository;
import com.examen.libreria.repository.LibroRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeed implements ApplicationRunner {

    private final AutorRepository autorRepository;
    private final GeneroRepository generoRepository;
    private final LibroRepository libroRepository;

    public DataSeed(AutorRepository autorRepository,
                    GeneroRepository generoRepository,
                    LibroRepository libroRepository) {
        this.autorRepository = autorRepository;
        this.generoRepository = generoRepository;
        this.libroRepository = libroRepository;
    }

    @Override
    public void run(org.springframework.boot.ApplicationArguments args) {
        // 1. Guardar primero las entidades independientes (2 autores y 3 géneros)
        Autor autor1 = autorRepository.save(new Autor("Isabel Allende", "Chilena", 83));
        Autor autor2 = autorRepository.save(new Autor("Isaac Asimov", "Estadounidense", 72));

        Genero cienciaFiccion = generoRepository.save(new Genero("Ciencia Ficción"));
        Genero realismoMagico = generoRepository.save(new Genero("Realismo Mágico"));
        Genero novela = generoRepository.save(new Genero("Novela"));

        // 2. Crear los 4 libros, asignar el owner de 1:N (setAutor) y el owner de N:M (getGeneros().add(...))
        Libro libro1 = new Libro("La casa de los espíritus", 1982);
        libro1.setAutor(autor1);
        libro1.getGeneros().add(realismoMagico);
        libro1.getGeneros().add(novela);
        libroRepository.save(libro1);

        Libro libro2 = new Libro("Eva Luna", 1987);
        libro2.setAutor(autor1);
        libro2.getGeneros().add(novela);
        libroRepository.save(libro2);

        Libro libro3 = new Libro("Fundación", 1951);
        libro3.setAutor(autor2);
        libro3.getGeneros().add(cienciaFiccion);
        libroRepository.save(libro3);

        Libro libro4 = new Libro("Yo, robot", 1950);
        libro4.setAutor(autor2);
        libro4.getGeneros().add(cienciaFiccion);
        libro4.getGeneros().add(novela);
        libroRepository.save(libro4);

        System.out.println("Datos iniciales cargados correctamente en la base de datos librería.");
    }
}