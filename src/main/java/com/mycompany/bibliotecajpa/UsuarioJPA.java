package com.mycompany.bibliotecajpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class UsuarioJPA {
    
    public static Usuario validarUsuario (Usuario u) {
        
        EntityManager manager = JPAConexao.conectar();
        
        try {
            Query consulta = 
                    manager.createQuery("SELECT u FROM usuario u WHERE u.login = :login AND u.senha = :senha");
                    consulta.setParameter("login", u.getLogin());
                    consulta.setParameter("senha", u.getSenha());
                    
                    List<Usuario> lista = consulta.getResultList();
                    
                    if(!lista.isEmpty()){
                        return lista.get(0);
                    }
        }catch(Exception e) {
            manager.getTransaction().rollback();
        }
        return null;
    }
}
