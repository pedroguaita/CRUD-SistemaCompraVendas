package dao;

import beans.Cliente;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private final Connection conn;

    public ClienteDAO() {
        this.conn = new Conexao().getConexao();
    }

    // Método para inserir
    public void inserir(Cliente c) {
        String sql = "INSERT INTO cliente (cli_codigo, cli_nome, cli_rua, cli_numero, cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try {
            //Cria um comando SQL preparado (PreparedStatement) usando a conexão (this.conn).
            //Esse comando vai usar a variável sql (que contém o INSERT).
            //Cada setString() preenche uma interrogação (?) do comando SQL, na ordem em que aparecem.

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, c.getCliCodigo());
            stmt.setString(2, c.getCliNome());
            stmt.setString(3, c.getCliRua());
            stmt.setString(4, c.getCliNumero());
            stmt.setString(5, c.getCliBairro());
            stmt.setString(6, c.getCliCidade());
            stmt.setString(7, c.getCliEstado());
            stmt.setString(8, c.getCliCep());
            stmt.setString(9, c.getCliEmail());
            stmt.setString(10, c.getCliTelefone());

            // Executa o comando SQL no banco de dados
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            // Caso ocorra erro durante a execução do SQL
            System.out.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }

    // Método para listar todos os clientes
    public List<Cliente> listar() {
         // Cria uma lista vazia que vai armazenar os clientes vindos do banco
        List<Cliente> lista = new ArrayList<>();
        
        // Comando SQL que seleciona todos os registros da tabela "cliente"
        String sql = "SELECT * FROM cliente";

        try {
            // Prepara o comando SQL para ser executado no banco
            PreparedStatement stmt = conn.prepareStatement(sql);

            // Executa a consulta e guarda o resultado em 'rs'
            ResultSet rs = stmt.executeQuery();

            // Enquanto existir próximo registro no banco, ele repete o bloco
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setCliCodigo(rs.getString("cli_codigo"));
                c.setCliNome(rs.getString("cli_nome"));
                c.setCliRua(rs.getString("cli_rua"));
                c.setCliNumero(rs.getString("cli_numero"));
                c.setCliBairro(rs.getString("cli_bairro"));
                c.setCliCidade(rs.getString("cli_cidade"));
                c.setCliEstado(rs.getString("cli_estado"));
                c.setCliCep(rs.getString("cli_cep"));
                c.setCliEmail(rs.getString("cli_email"));
                c.setCliTelefone(rs.getString("cli_telefone"));

                // Adiciona o cliente à lista
                lista.add(c);
            }

            // Fecha os objetos para liberar memória
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }

        // Retorna a lista preenchida
        return lista;
    }
}
