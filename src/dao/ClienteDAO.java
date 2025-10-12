package dao;                    // Pacote onde ficam as classes de acesso a dados (DAO)

import beans.Cliente;           // Entidade Cliente
import conexao.Conexao;         // Classe responsável por abrir conexão com o banco
import java.sql.*;              // JDBC
import java.util.ArrayList;     // Implementação de List
import java.util.List;          // Interface List

public class ClienteDAO {

    private final Connection conn; // Conexão ativa com o banco

    public ClienteDAO() {
        // Ao criar o DAO, já obtemos uma Connection pronta para uso
        this.conn = new Conexao().getConexao();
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

        // try-with-resources fecha o PreparedStatement automaticamente
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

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

            // DML: prefira executeUpdate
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

        // stmt e rs serão fechados automaticamente
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setCliCodigo(rs.getInt("cli_codigo"));   // INT -> bean int
                c.setCliNome(rs.getString("cli_nome"));
                c.setCliRua(rs.getString("cli_rua"));
                c.setCliNumero(rs.getInt("cli_numero"));   // INT -> bean int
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
