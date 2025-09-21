package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.time.LocalDate;

/*
ENUNCIADO:
1) Inserta al menos 3 clientes y 3 libros con datos realistas.
2) Varía fechas (fechaRegistro y fechaPublicacion), genera 1 libro con descripcion = NULL y 1 con stock = 0.
3) Imprime los IDs generados.
Restricciones:
- Usa tipos explícitos (sin var).
- Maneja transacción (begin/commit/rollback).
*/
public class Activity01_InsertarClientesYLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // Crear clientes
            Cliente cliente1 = new Cliente();
            cliente1.setNombre("Juan Pérez");
            cliente1.setEmail("juan.perez@email.com");
            cliente1.setCiudad("Madrid");
            cliente1.setEdad(25);
            cliente1.setActivo(true);
            cliente1.setFechaRegistro(LocalDate.of(2024, 1, 15));
            entityManager.persist(cliente1);

            Cliente cliente2 = new Cliente();
            cliente2.setNombre("María García");
            cliente2.setEmail("maria.garcia@email.com");
            cliente2.setCiudad("Barcelona");
            cliente2.setEdad(30);
            cliente2.setActivo(true);
            cliente2.setFechaRegistro(LocalDate.of(2024, 2, 20));
            entityManager.persist(cliente2);

            Cliente cliente3 = new Cliente();
            cliente3.setNombre("Carlos López");
            cliente3.setEmail("carlos.lopez@email.com");
            cliente3.setCiudad("Valencia");
            cliente3.setEdad(35);
            cliente3.setActivo(false);
            cliente3.setFechaRegistro(LocalDate.of(2024, 3, 10));
            entityManager.persist(cliente3);

            // Crear libros
            Libro libro1 = new Libro();
            libro1.setTitulo("El Quijote");
            libro1.setAutorNombre("Miguel de Cervantes");
            libro1.setGenero("Clásico");
            libro1.setPrecio(new BigDecimal("25.50"));
            libro1.setStock(10);
            libro1.setActivo(true);
            libro1.setFechaPublicacion(LocalDate.of(1605, 1, 1));
            libro1.setDescripcion("Obra maestra de la literatura española");
            entityManager.persist(libro1);

            Libro libro2 = new Libro();
            libro2.setTitulo("Cien Años de Soledad");
            libro2.setAutorNombre("Gabriel García Márquez");
            libro2.setGenero("Realismo Mágico");
            libro2.setPrecio(new BigDecimal("18.75"));
            libro2.setStock(0); // Stock = 0 como se requiere
            libro2.setActivo(true);
            libro2.setFechaPublicacion(LocalDate.of(1967, 5, 30));
            libro2.setDescripcion(null); // Descripción NULL como se requiere
            entityManager.persist(libro2);

            Libro libro3 = new Libro();
            libro3.setTitulo("1984");
            libro3.setAutorNombre("George Orwell");
            libro3.setGenero("Distopía");
            libro3.setPrecio(new BigDecimal("22.00"));
            libro3.setStock(5);
            libro3.setActivo(true);
            libro3.setFechaPublicacion(LocalDate.of(1949, 6, 8));
            libro3.setDescripcion("Novela distópica sobre control totalitario");
            entityManager.persist(libro3);

            entityManager.getTransaction().commit();

            // Imprimir IDs creados
            System.out.println("Clientes creados:");
            System.out.println("ID Cliente 1: " + cliente1.getId());
            System.out.println("ID Cliente 2: " + cliente2.getId());
            System.out.println("ID Cliente 3: " + cliente3.getId());
            
            System.out.println("\nLibros creados:");
            System.out.println("ID Libro 1: " + libro1.getId());
            System.out.println("ID Libro 2: " + libro2.getId());
            System.out.println("ID Libro 3: " + libro3.getId());
            
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}