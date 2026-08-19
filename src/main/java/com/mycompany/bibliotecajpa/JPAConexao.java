package com.mycompany.bibliotecajpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JPAConexao {
    
    private static String PERSISTENCE_UNIT = "biblioteca-PU";
    private static EntityManager manager;
    private static EntityManagerFactory factory;
    /*
    EntityManagerFactory ====> CRIA ===> EntityManager ====> Conversa com o banco 
    */
    
    /*public static EntityManager conectar(){
        if(factory == null || !factory.isOpen()) {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        
        if(manager == null || !manager.isOpen()) {
            manager = factory.createEntityManager();
        }
        
        return manager;
    }*/
    
    public static EntityManager conectar() {

        if (factory == null || !factory.isOpen()) {

            Map<String, String> propriedades = new HashMap<>();

            propriedades.put(
                    "jakarta.persistence.jdbc.url",
                    System.getenv("DB_URL")
            );

            propriedades.put(
                    "jakarta.persistence.jdbc.user",
                    System.getenv("DB_USER")
            );

            propriedades.put(
                    "jakarta.persistence.jdbc.password",
                    System.getenv("DB_PASSWORD")
            );

            factory = Persistence.createEntityManagerFactory(
                    PERSISTENCE_UNIT,
                    propriedades
            );
        }

        if (manager == null || !manager.isOpen()) {
            manager = factory.createEntityManager();
        }

        return manager;
    }
    
}
