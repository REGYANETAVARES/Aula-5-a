package com.mycompany.sistemadatabase;

public class DatabaseAccessThread implements Runnable {

    private String nomeThread;

    public DatabaseAccessThread(String nomeThread) {
        this.nomeThread = nomeThread;
    }

    @Override
    public void run() {
        // Cada thread pede a instancia do gerenciador
        DatabaseConnectionManager gerenciador = 
            DatabaseConnectionManager.getInstancia();

        System.out.println(
            "[" + nomeThread + "] " +
            "Instancia obtida: " + gerenciador.hashCode()
        );

        gerenciador.executarQuery(
            "SELECT * FROM usuarios -- " + nomeThread
        );
    }
}