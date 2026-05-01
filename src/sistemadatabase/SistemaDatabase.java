package com.mycompany.sistemadatabase;

public class SistemaDatabase {

    public static void main(String[] args) {

        System.out.println("=== INICIANDO SISTEMA DE BANCO DE DADOS ===\n");

        // Criando 5 threads para acessar o banco
        Thread t1 = new Thread(new DatabaseAccessThread("Thread-1"));
        Thread t2 = new Thread(new DatabaseAccessThread("Thread-2"));
        Thread t3 = new Thread(new DatabaseAccessThread("Thread-3"));
        Thread t4 = new Thread(new DatabaseAccessThread("Thread-4"));
        Thread t5 = new Thread(new DatabaseAccessThread("Thread-5"));

        // Iniciando todas as threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        // Aguarda todas terminarem
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch (InterruptedException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== VERIFICANDO SINGLETON ===");
        
        // Prova que e a mesma instancia
        DatabaseConnectionManager g1 = DatabaseConnectionManager.getInstancia();
        DatabaseConnectionManager g2 = DatabaseConnectionManager.getInstancia();
        
        System.out.println("Instancia 1: " + g1.hashCode());
        System.out.println("Instancia 2: " + g2.hashCode());
        
        if (g1 == g2) {
            System.out.println("SINGLETON CONFIRMADO! Mesma instancia para todas as threads!");
        }

        System.out.println("\n=== SISTEMA FINALIZADO ===");
    }
}