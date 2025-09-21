package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.Arrays;
import java.util.List;

/*
ENUNCIADO:
Consulta clientes cuya ciudad esté en una lista (IN :ciudades),
por ejemplo: ["Guatemala","Antigua","Cobán"].
Imprime resultados.
*/
public class Activity14_IN_ListaDeCiudadesClientes {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Lista de ciudades a buscar
            List<String> ciudades = Arrays.asList("Guatemala", "Antigua", "Cobán");
            
            // Consulta JPQL con IN
            TypedQuery<Cliente> query = entityManager.createQuery(
                "SELECT c FROM Cliente c WHERE c.ciudad IN :ciudades", 
                Cliente.class);
            
            // Configurar parámetro
            query.setParameter("ciudades", ciudades);
            
            // Ejecutar consulta
            List<Cliente> clientes = query.getResultList();
            
            // Imprimir resultados
            System.out.println("=== Clientes de las ciudades: " + ciudades + " ===");
            System.out.println("Total encontrados: " + clientes.size());
            System.out.println();
            
            if (clientes.isEmpty()) {
                System.out.println("No se encontraron clientes en esas ciudades.");
            } else {
                for (int i = 0; i < clientes.size(); i++) {
                    Cliente cliente = clientes.get(i);
                    System.out.println((i + 1) + ". " + cliente.getNombre() + 
                                     " - " + cliente.getCiudad() + 
                                     " - " + cliente.getEmail() + 
                                     " - Edad: " + cliente.getEdad());
                }
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}