package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.math.BigDecimal;
import java.util.List;

/*
ENUNCIADO:
Consulta libros con precio entre 150 y 800 (inclusive) usando BETWEEN.
Ordena por precio ASC e imprime.
*/
public class Activity11_RangosPrecioBetweenLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Consulta JPQL con BETWEEN para rango de precios
            TypedQuery<Libro> query = entityManager.createQuery(
                "SELECT l FROM Libro l " +
                "WHERE l.precio BETWEEN :min AND :max " +
                "ORDER BY l.precio ASC", 
                Libro.class);
            
            // Configurar parámetros
            query.setParameter("min", new BigDecimal("150"));
            query.setParameter("max", new BigDecimal("800"));
            
            // Ejecutar consulta
            List<Libro> libros = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Libros con precio entre $150 y $800 ===");
            System.out.println("Ordenados por precio ASC");
            System.out.println("Total encontrados: " + libros.size());
            System.out.println();
            
            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros en ese rango de precios.");
            } else {
                for (int i = 0; i < libros.size(); i++) {
                    Libro libro = libros.get(i);
                    System.out.println((i + 1) + ". " + libro.getTitulo() + 
                                     " - " + libro.getAutorNombre() + 
                                     " - $" + libro.getPrecio() + 
                                     " - " + libro.getGenero());
                }
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}