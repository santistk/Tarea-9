package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

/*
ENUNCIADO:
Usa la NamedQuery "Cliente.buscarPorEmail" para buscar un cliente por correo.
Imprime el resultado o un mensaje si no existe.
*/
public class Activity08_BuscarClienteNamedQuery {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Buscar cliente por email usando NamedQuery
            String emailBuscado = "maria.garcia@email.com";
            
            try {
                TypedQuery<Cliente> query = entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class);
                query.setParameter("email", emailBuscado);
                Cliente cliente = query.getSingleResult();
                
                System.out.println("=== Cliente encontrado ===");
                System.out.println("ID: " + cliente.getId());
                System.out.println("Nombre: " + cliente.getNombre());
                System.out.println("Email: " + cliente.getEmail());
                System.out.println("Ciudad: " + cliente.getCiudad());
                System.out.println("Edad: " + cliente.getEdad());
                System.out.println("Activo: " + cliente.getActivo());
                System.out.println("Fecha Registro: " + cliente.getFechaRegistro());
                
            } catch (jakarta.persistence.NoResultException e) {
                System.out.println("No se encontró ningún cliente con el email: " + emailBuscado);
            }
            
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}