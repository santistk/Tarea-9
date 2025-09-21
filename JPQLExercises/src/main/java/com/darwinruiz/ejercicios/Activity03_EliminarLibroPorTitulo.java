package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

/*
ENUNCIADO:
Elimina un libro buscándolo por título exacto con JPQL.
Restricciones:
- Usa getSingleResult() o maneja lista vacía.
- Transacción obligatoria.
*/
public class Activity03_EliminarLibroPorTitulo {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // Buscar libro por título exacto
            String tituloBuscado = "1984";
            TypedQuery<Libro> query = entityManager.createQuery(
                "SELECT l FROM Libro l WHERE l.titulo = :titulo", Libro.class);
            query.setParameter("titulo", tituloBuscado);
            
            try {
                Libro libro = query.getSingleResult();
                
                System.out.println("Libro encontrado para eliminar:");
                System.out.println("ID: " + libro.getId());
                System.out.println("Título: " + libro.getTitulo());
                System.out.println("Autor: " + libro.getAutorNombre());
                System.out.println("Género: " + libro.getGenero());
                
                // Eliminar el libro
                entityManager.remove(libro);
                System.out.println("\nLibro eliminado exitosamente.");
                
            } catch (jakarta.persistence.NoResultException e) {
                System.out.println("No se encontró ningún libro con el título: " + tituloBuscado);
            }

            entityManager.getTransaction().commit();
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}