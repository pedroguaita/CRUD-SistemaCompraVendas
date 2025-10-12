package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    // Ajuste usuário/senha/porta e timezone
    private static final String URL = 
        "jdbc:mysql://localhost:3306/bd_compras_vendas?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo";
    private static final String USER = "root";
    private static final String PASS = "Scoobyguaita2010";

    // Abre e retorna a conexão
    public Connection getConexao() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexão realizada com sucesso!");
            return conn;
        } catch (Exception e) {
            System.out.println("Erro ao conectar no BD: " + e.getMessage());
            return null;
        }
    }
}
