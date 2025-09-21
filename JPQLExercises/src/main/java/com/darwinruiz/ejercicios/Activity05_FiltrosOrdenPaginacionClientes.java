package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

/*
ENUNCIADO:
Consulta clientes cuyo nombre contenga 'a' (case-insensitive),
ordena por ciudad ASC, y devuelve la página 2 (tamaño 3).
Imprime los resultados.
*/
public class Activity05_FiltrosOrdenPaginacionClientes {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Crear TypedQuery con LOWER(nombre) LIKE :patron, ORDER BY ciudad
            TypedQuery<Cliente> query = entityManager.createQuery(
                "SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE :patron ORDER BY c.ciudad ASC", 
                Cliente.class);
            
            // Configurar parámetro para búsqueda case-insensitive
            query.setParameter("patron", "%a%");
            
            // Configurar paginación: página 2 (tamaño 3)
            // Página 2 significa saltar los primeros 3 registros (página 1)
            query.setFirstResult(3);  // Saltar los primeros 3 registros
            query.setMaxResults(3);   // Tomar máximo 3 registros
            
            // Ejecutar consulta
            List<Cliente> clientes = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Clientes cuyo nombre contiene 'a' (página 2, tamaño 3) ===");
            System.out.println("Ordenados por ciudad ASC");
            System.out.println("Total de resultados en esta página: " + clientes.size());
            System.out.println();
            
            for (int i = 0; i < clientes.size(); i++) {
                Cliente cliente = clientes.get(i);
                System.out.println((i + 1) + ". " + cliente.getNombre() + 
                                 " - " + cliente.getCiudad() + 
                                 " - " + cliente.getEmail() + 
                                 " - Edad: " + cliente.getEdad());
            }
            
            if (clientes.isEmpty()) {
                System.out.println("No se encontraron clientes en esta página.");
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}