package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

/*
ENUNCIADO:
Usa la NamedQuery "Cliente.buscarPorEmail" para encontrar un cliente por email
y actualizar su nombre y ciudad.
Restricciones:
- Maneja transacción.
- Si no encuentra, muestra un mensaje.
*/
public class Activity02_ActualizarClientePorEmail {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // Buscar cliente por email usando NamedQuery
            String emailBuscado = "juan.perez@email.com";
            TypedQuery<Cliente> query = entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class);
            query.setParameter("email", emailBuscado);
            
            try {
                Cliente cliente = query.getSingleResult();
                
                // Mostrar datos originales
                System.out.println("Cliente encontrado:");
                System.out.println("Nombre original: " + cliente.getNombre());
                System.out.println("Ciudad original: " + cliente.getCiudad());
                
                // Actualizar campos
                cliente.setNombre("Juan Carlos Pérez");
                cliente.setCiudad("Sevilla");
                
                // Hacer merge (aunque no es estrictamente necesario con JPA, es buena práctica)
                entityManager.merge(cliente);
                
                System.out.println("\nCliente actualizado:");
                System.out.println("Nuevo nombre: " + cliente.getNombre());
                System.out.println("Nueva ciudad: " + cliente.getCiudad());
                
            } catch (jakarta.persistence.NoResultException e) {
                System.out.println("No se encontró ningún cliente con el email: " + emailBuscado);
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