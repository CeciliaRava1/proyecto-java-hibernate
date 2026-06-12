package com.modelo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        // Inicializa la configuración de Hibernate
        Configuration config = new Configuration();
        
        // Registrar explícitamente las clases anotadas
        config.addAnnotatedClass(Provincia.class);
        config.addAnnotatedClass(Tiempo.class);
        config.addAnnotatedClass(AccesoInternet.class);
        config.addAnnotatedClass(AccesoTelefonia.class);
        config.addAnnotatedClass(AccesoTelevision.class);
        
        config.configure(); // Lee el archivo hibernate.cfg.xml

        try (SessionFactory sessionFactory = config.buildSessionFactory();
             Session session = sessionFactory.openSession()) {
            
            System.out.println("¡Conexión exitosa! Las tablas se han mapeado en pgAdmin.");
            
            // Opcional: Podés meter un bloque de transacciones acá para persistir datos de prueba.
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}