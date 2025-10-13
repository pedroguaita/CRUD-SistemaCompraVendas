package dao; 

import beans.Cliente;          
import conexao.Conexao;       

import java.sql.Connection;    // conexão JDBC
import java.sql.PreparedStatement; 
import java.sql.ResultSet;     // resultado de SELECT
import java.sql.SQLException;  // exceções do JDBC
import java.util.ArrayList;    // implementação de List
import java.util.List;         // interface de lista

public class ClienteDAO {

    
    private Connection conn; // conexão com o banco

    public ClienteDAO() {
        // abre e guarda a Connection
        this.conn = new Conexao().getConexao();
    }

    
    public void inserir(Cliente c) {
        
        String sql = "INSERT INTO cliente (cli_codigo, cli_nome, cli_rua, cli_numero, "
                   + "cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone) "
                   + "VALUES (?,?,?,?,?,?,?,?,?,?)";
        try {
           
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1,  c.getCliCodigo());
            stmt.setString(2, c.getCliNome());
            stmt.setString(3, c.getCliRua());
            stmt.setInt(4,  c.getCliNumero());
            stmt.setString(5, c.getCliBairro());
            stmt.setString(6, c.getCliCidade());
            stmt.setString(7, c.getCliEstado());
            stmt.setString(8, c.getCliCep());
            stmt.setString(9, c.getCliEmail());
            stmt.setString(10, c.getCliTelefone());

            stmt.execute();
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir cliente: " + ex.getMessage());
        }
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT cli_codigo, cli_nome, cli_rua, cli_numero, "
                   + "cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone "
                   + "FROM cliente ORDER BY cli_codigo";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // cria um Cliente e preenche com os dados da linha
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

                // adiciona na lista de retorno
                lista.add(c);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar clientes: " + ex.getMessage());
        }
        return lista;
    }
}
