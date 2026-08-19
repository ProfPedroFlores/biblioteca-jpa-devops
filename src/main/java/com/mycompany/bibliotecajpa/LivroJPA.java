package com.mycompany.bibliotecajpa;

import jakarta.persistence.EntityManager;
import java.util.List;

public class LivroJPA {
    
    public static void cadastrar(Livro l) {
        EntityManager manager = JPAConexao.conectar();
        try {
            manager.getTransaction().begin(); //Inicia uma transação de dados
            manager.persist(l);//Salva o objeto
            manager.getTransaction().commit();//Confirma a gravação
        } catch (Exception e) {
            manager.getTransaction().rollback(); //Desfazer as transações
        }
    }
    
    public static List<Livro> filtrarTodos(){
        EntityManager manager = JPAConexao.conectar();
        
        return manager.createQuery("FROM livro", Livro.class).getResultList();
    }
    
    public static List<Livro> filtrarPorTitulo(String titulo) {
        EntityManager manager = JPAConexao.conectar();
        
        return manager.createQuery("FROM livro WHERE titulo = :titulo", Livro.class)
                .setParameter("titulo", titulo)
                .getResultList();
    }
    
    public static void removerLivro(int id) {
        EntityManager manager = JPAConexao.conectar();
        
        try {
            manager.getTransaction().begin(); //Inicia a transação de dados
            
            Livro l = manager.find(Livro.class, id); //Indica pro manager qual a entidade e qual o atributo
            
            if(l != null) { //Verifica se o objeto não está vazio
                manager.remove(l); //DELETE no banco
            }
            
            manager.getTransaction().commit(); //Confirma a operação (Manda a informação pro banco)
        }catch(Exception e) {
            manager.getTransaction().rollback();
        }
    }
}
