package dao;                    

import beans.Cliente;           
import conexao.Conexao;         
import java.sql.*;              // JDBC (Java Database Connectivity.) API padrão do Java para conectar, enviar comandos SQL e ler dados de bancos
import java.util.ArrayList;     // Implementação de List
import java.util.List;          // Interface List

public class ClienteDAO {

    private Conexao conexao;          // instância da classe de conexão
    private Connection conn;          // Conexão ativa com o banco

    public ClienteDAO() {
        //criar o DAO, Connection pronta para uso
        this.conexao = new Conexao();
        this.conn    = this.conexao.getConexao();
    }

    /**
     * Insere um cliente na tabela 'cliente'.
     */
    public void inserir(Cliente c) {
        // Placeholders (?) na mesma ordem das colunas
        final String sql =
            "INSERT INTO cliente (" +
            "cli_codigo, cli_nome, cli_rua, cli_numero, " +
            "cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone" +
            ") VALUES (?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1,  c.getCliCodigo());      // PK (INT)
            stmt.setString(2, c.getCliNome());      // Nome
            stmt.setString(3, c.getCliRua());       // Rua
            stmt.setInt(4,  c.getCliNumero());      // Número (INT)
            stmt.setString(5, c.getCliBairro());    // Bairro
            stmt.setString(6, c.getCliCidade());    // Cidade
            stmt.setString(7, c.getCliEstado());    // UF
            stmt.setString(8, c.getCliCep());       // CEP
            stmt.setString(9, c.getCliEmail());     // E-mail
            stmt.setString(10, c.getCliTelefone()); // Telefone

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }

    /**
     * Retorna todos os clientes cadastrados.
     */
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();

        final String sql =
            "SELECT cli_codigo, cli_nome, cli_rua, cli_numero, " +
            "cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone " +
            "FROM cliente ORDER BY cli_codigo";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setCliCodigo(rs.getInt("cli_codigo"));   
                c.setCliNome(rs.getString("cli_nome"));
                c.setCliRua(rs.getString("cli_rua"));
                c.setCliNumero(rs.getInt("cli_numero"));   
                c.setCliBairro(rs.getString("cli_bairro"));
                c.setCliCidade(rs.getString("cli_cidade"));
                c.setCliEstado(rs.getString("cli_estado"));
                c.setCliCep(rs.getString("cli_cep"));
                c.setCliEmail(rs.getString("cli_email"));
                c.setCliTelefone(rs.getString("cli_telefone"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }
        return lista;
    }
}
