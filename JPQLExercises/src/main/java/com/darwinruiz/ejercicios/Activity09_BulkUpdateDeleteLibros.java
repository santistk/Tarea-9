package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

/*
ENUNCIADO:
1) Bulk UPDATE: poner activo = FALSE donde stock = 0.
2) Bulk DELETE: eliminar libros con precio < 100.
Imprime cantidades afectadas.
*/
public class Activity09_BulkUpdateDeleteLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // 1) Bulk UPDATE: poner activo = FALSE donde stock = 0
            Query updateQuery = entityManager.createQuery(
                "UPDATE Libro l SET l.activo = FALSE WHERE l.stock = 0");
            int librosActualizados = updateQuery.executeUpdate();
            System.out.println("Libros actualizados (activo = FALSE donde stock = 0): " + librosActualizados);

            // 2) Bulk DELETE: eliminar libros con precio < 100
            Query deleteQuery = entityManager.createQuery(
                "DELETE FROM Libro l WHERE l.precio < 100");
            int librosEliminados = deleteQuery.executeUpdate();
            System.out.println("Libros eliminados (precio < 100): " + librosEliminados);

            entityManager.getTransaction().commit();
            
            System.out.println("\n=== Resumen de operaciones bulk ===");
            System.out.println("Total libros actualizados: " + librosActualizados);
            System.out.println("Total libros eliminados: " + librosEliminados);
            
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}