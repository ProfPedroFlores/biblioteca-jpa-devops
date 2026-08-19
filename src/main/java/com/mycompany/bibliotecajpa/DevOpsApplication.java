package com.mycompany.bibliotecajpa;

import java.util.List;

public class DevOpsApplication {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   BIBLIOTECA JPA - DEVOPS");
        System.out.println("=================================");

        System.out.println("\nConectando ao banco de dados...");

        List<Livro> livros = LivroJPA.filtrarTodos();

        System.out.println("\nConexão realizada com sucesso!");
        System.out.println("Livros encontrados: " + livros.size());

        System.out.println("\nLista de livros:");

        for (Livro livro : livros) {
            System.out.println(
                    livro.getId()
                    + " - "
                    + livro.getTitulo()
                    + " | "
                    + livro.getAutor()
                    + " | "
                    + livro.getDataLancamento()
            );
        }

        System.out.println("\nAplicação executada com sucesso!");

        try {

            while (true) {

                Thread.sleep(30000);

                System.out.println(
                        "Biblioteca JPA continua em execução..."
                );
            }

        } catch (InterruptedException e) {

            System.out.println("Aplicação encerrada.");

            Thread.currentThread().interrupt();
        }
    }
}
