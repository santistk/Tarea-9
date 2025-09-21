package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

/*
ENUNCIADO:
Trae los libros cuyo título termine en 'o' (insensible a mayúsculas)
y cuyo género empiece con 'fic' (ej. 'Ficción').
Ordena por titulo ASC.
*/
public class Activity10_LikeCaseInsensitiveLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Consulta JPQL con LIKE case-insensitive
            TypedQuery<Libro> query = entityManager.createQuery(
                "SELECT l FROM Libro l " +
                "WHERE LOWER(l.titulo) LIKE :finTitulo " +
                "AND LOWER(l.genero) LIKE :inicioGenero " +
                "ORDER BY l.titulo ASC", 
                Libro.class);
            
            // Configurar parámetros
            query.setParameter("finTitulo", "%o");  // Título que termine en 'o'
            query.setParameter("inicioGenero", "fic%");  // Género que empiece con 'fic'
            
            // Ejecutar consulta
            List<Libro> libros = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Libros cuyo título termina en 'o' y género empieza con 'fic' ===");
            System.out.println("Ordenados por título ASC");
            System.out.println("Total encontrados: " + libros.size());
            System.out.println();
            
            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros que cumplan los criterios.");
            } else {
                for (int i = 0; i < libros.size(); i++) {
                    Libro libro = libros.get(i);
                    System.out.println((i + 1) + ". " + libro.getTitulo() + 
                                     " - " + libro.getAutorNombre() + 
                                     " - " + libro.getGenero() + 
                                     " - $" + libro.getPrecio());
                }
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}