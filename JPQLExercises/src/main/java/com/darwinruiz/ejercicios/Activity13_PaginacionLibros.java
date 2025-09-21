package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

/*
ENUNCIADO:
Imprime libros paginando de 5 en 5, recorriendo todas las páginas.
Ordena por id ASC.
*/
public class Activity13_PaginacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Crear query base
            TypedQuery<Libro> query = entityManager.createQuery(
                "SELECT l FROM Libro l ORDER BY l.id ASC", 
                Libro.class);
            
            int tamanoPagina = 5;
            int numeroPagina = 1;
            int offset = 0;
            boolean hayMasPaginas = true;
            
            System.out.println("=== Paginación de libros (5 por página) ===");
            System.out.println("Ordenados por ID ASC");
            System.out.println();
            
            while (hayMasPaginas) {
                // Configurar paginación
                query.setFirstResult(offset);
                query.setMaxResults(tamanoPagina);
                
                // Ejecutar consulta
                List<Libro> libros = query.getResultList();
                
                if (libros.isEmpty()) {
                    hayMasPaginas = false;
                } else {
                    System.out.println("--- PÁGINA " + numeroPagina + " ---");
                    System.out.println("Libros " + (offset + 1) + " a " + (offset + libros.size()));
                    System.out.println();
                    
                    for (int i = 0; i < libros.size(); i++) {
                        Libro libro = libros.get(i);
                        System.out.println((offset + i + 1) + ". ID: " + libro.getId() + 
                                         " - " + libro.getTitulo() + 
                                         " - " + libro.getAutorNombre() + 
                                         " - $" + libro.getPrecio());
                    }
                    
                    System.out.println();
                    System.out.println("Total en esta página: " + libros.size());
                    System.out.println();
                    
                    // Preparar siguiente página
                    offset += tamanoPagina;
                    numeroPagina++;
                    
                    // Si la página actual tiene menos elementos que el tamaño de página,
                    // significa que es la última página
                    if (libros.size() < tamanoPagina) {
                        hayMasPaginas = false;
                    }
                }
            }
            
            System.out.println("=== Fin de la paginación ===");
            System.out.println("Total de páginas mostradas: " + (numeroPagina - 1));
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}