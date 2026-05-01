package com.mycompany.sistemadatabase;

public class DatabaseConnectionManager {

    // Instancia unica — static
    private static DatabaseConnectionManager instancia;

    private String conexao;

    // Construtor PRIVADO — ninguem pode dar new
    private DatabaseConnectionManager() {
        this.conexao = "Conexao com Banco de Dados estabelecida!";
        System.out.println("DatabaseConnectionManager criado!");
    }

    // Metodo sincronizado — evita problemas com multiplas threads
    public static synchronized DatabaseConnectionManager getInstancia() {
        if (instancia == null) {
            instancia = new DatabaseConnectionManager();
        }
        return instancia;
    }

    public String getConexao() {
        return conexao;
    }

    public void executarQuery(String query) {
        System.out.println("[DB] Executando query: " + query);
    }
}