package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;

/*
ENUNCIADO:
Agrupa libros por género y muestra:
- COUNT(*), AVG(precio), SUM(stock)
Ordena por género ASC.
*/
public class Activity06_AgruparLibrosPorGenero {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Consulta JPQL para agrupar libros por género
            Query query = entityManager.createQuery(
                "SELECT l.genero, COUNT(l), AVG(l.precio), SUM(l.stock) " +
                "FROM Libro l " +
                "GROUP BY l.genero " +
                "ORDER BY l.genero ASC");
            
            // Ejecutar consulta
            @SuppressWarnings("unchecked")
            List<Object[]> resultados = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Agrupación de libros por género ===");
            System.out.println("Género\t\t\tCantidad\tPrecio Promedio\t\tStock Total");
            System.out.println("=".repeat(80));
            
            for (Object[] fila : resultados) {
                String genero = (String) fila[0];
                Long cantidad = (Long) fila[1];
                Double precioPromedio = (Double) fila[2];
                Long stockTotal = (Long) fila[3];
                
                // Formatear precio promedio con 2 decimales
                String precioFormateado = String.format("%.2f", precioPromedio);
                
                System.out.printf("%-20s\t%d\t\t%s\t\t%d%n", 
                    genero, cantidad, precioFormateado, stockTotal);
            }
            
            System.out.println("=".repeat(80));
            System.out.println("Total de géneros: " + resultados.size());
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}