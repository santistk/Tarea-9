package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

/*
ENUNCIADO:
1) Lista todos los clientes ordenados por nombre (JPQL).
2) Toma el primero de la lista y búscalo con entityManager.find() por ID.
3) Imprime ambos resultados.
*/
public class Activity04_ListarClientesYFind {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Listar todos los clientes ordenados por nombre
            TypedQuery<Cliente> query = entityManager.createQuery(
                "SELECT c FROM Cliente c ORDER BY c.nombre", Cliente.class);
            List<Cliente> clientes = query.getResultList();
            
            System.out.println("=== Lista de clientes ordenados por nombre ===");
            for (int i = 0; i < clientes.size(); i++) {
                Cliente cliente = clientes.get(i);
                System.out.println((i + 1) + ". " + cliente.getNombre() + " - " + cliente.getEmail() + " - " + cliente.getCiudad());
            }
            
            // Si hay clientes, buscar el primero por ID usando find()
            if (!clientes.isEmpty()) {
                Cliente primerCliente = clientes.get(0);
                Long idPrimerCliente = primerCliente.getId();
                
                System.out.println("\n=== Buscando cliente por ID usando find() ===");
                System.out.println("ID a buscar: " + idPrimerCliente);
                
                Cliente clienteEncontrado = entityManager.find(Cliente.class, idPrimerCliente);
                
                if (clienteEncontrado != null) {
                    System.out.println("Cliente encontrado con find():");
                    System.out.println("ID: " + clienteEncontrado.getId());
                    System.out.println("Nombre: " + clienteEncontrado.getNombre());
                    System.out.println("Email: " + clienteEncontrado.getEmail());
                    System.out.println("Ciudad: " + clienteEncontrado.getCiudad());
                    System.out.println("Edad: " + clienteEncontrado.getEdad());
                    System.out.println("Activo: " + clienteEncontrado.getActivo());
                    System.out.println("Fecha Registro: " + clienteEncontrado.getFechaRegistro());
                } else {
                    System.out.println("No se encontró el cliente con ID: " + idPrimerCliente);
                }
            } else {
                System.out.println("No hay clientes en la base de datos.");
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}