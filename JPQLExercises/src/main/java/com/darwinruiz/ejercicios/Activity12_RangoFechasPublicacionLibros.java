package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.List;

/*
ENUNCIADO:
Listar libros publicados entre dos fechas (inclusive) con BETWEEN sobre fechaPublicacion.
Ordena por fechaPublicacion DESC.
Sugerencia: usa LocalDate.now().minusDays(...) para variar.
*/
public class Activity12_RangoFechasPublicacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Consulta JPQL con BETWEEN para rango de fechas
            TypedQuery<Libro> query = entityManager.createQuery(
                "SELECT l FROM Libro l " +
                "WHERE l.fechaPublicacion BETWEEN :fechaInicio AND :fechaFin " +
                "ORDER BY l.fechaPublicacion DESC", 
                Libro.class);
            
            // Configurar parámetros de fechas
            LocalDate fechaFin = LocalDate.now();
            LocalDate fechaInicio = LocalDate.now().minusDays(10);
            
            query.setParameter("fechaInicio", fechaInicio);
            query.setParameter("fechaFin", fechaFin);
            
            // Ejecutar consulta
            List<Libro> libros = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Libros publicados entre " + fechaInicio + " y " + fechaFin + " ===");
            System.out.println("Ordenados por fecha de publicación DESC");
            System.out.println("Total encontrados: " + libros.size());
            System.out.println();
            
            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros publicados en ese rango de fechas.");
            } else {
                for (int i = 0; i < libros.size(); i++) {
                    Libro libro = libros.get(i);
                    System.out.println((i + 1) + ". " + libro.getTitulo() + 
                                     " - " + libro.getAutorNombre() + 
                                     " - " + libro.getFechaPublicacion() + 
                                     " - $" + libro.getPrecio());
                }
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}