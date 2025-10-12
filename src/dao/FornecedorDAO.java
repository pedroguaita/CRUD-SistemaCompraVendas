package dao;

import beans.Fornecedor;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Fornecedor
 * Responsável por inserir e listar fornecedores.
 */
public class FornecedorDAO {

    private Conexao conexao;
    private final Connection conn; // Connection ativa

    public FornecedorDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    /**
     * Insere um fornecedor.
     */
    public void inserir(Fornecedor f) {
        final String sql =
            "INSERT INTO fornecedor (" +
            " for_codigo, for_nome, for_nome_fant, for_cnpj, " +
            " for_rua, for_numero, for_bairro, for_cidade, " +
            " for_estado, for_cep, for_email, for_telefone" +
            ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            // Bind dos valores
            stmt.setInt(1,    f.getForCodigo());
            stmt.setString(2, f.getForNome());
            stmt.setString(3, f.getForNomeFant());
            stmt.setString(4, f.getForCnpj());
            stmt.setString(5, f.getForRua());
            stmt.setInt(6,    f.getForNumero());
            stmt.setString(7, f.getForBairro());
            stmt.setString(8, f.getForCidade());
            stmt.setString(9, f.getForEstado());
            stmt.setString(10, f.getForCep());
            stmt.setString(11, f.getForEmail());
            stmt.setString(12, f.getForTelefone());

            stmt.executeUpdate();

        } catch (Exception ex) {
            System.out.println("Erro ao inserir fornecedor: " + ex.getMessage());
        }
    }

    /**
     * Lista todos os fornecedores.
     */
    public List<Fornecedor> listar() {
        List<Fornecedor> lista = new ArrayList<>();

        final String sql =
            "SELECT for_codigo, for_nome, for_nome_fant, for_cnpj, " +
            "       for_rua, for_numero, for_bairro, for_cidade, " +
            "       for_estado, for_cep, for_email, for_telefone " +
            "FROM fornecedor ORDER BY for_codigo";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor();

                f.setForCodigo(rs.getInt("for_codigo"));
                f.setForNome(rs.getString("for_nome"));
                f.setForNomeFant(rs.getString("for_nome_fant"));
                f.setForCnpj(rs.getString("for_cnpj"));
                f.setForRua(rs.getString("for_rua"));
                f.setForNumero(rs.getInt("for_numero"));
                f.setForBairro(rs.getString("for_bairro"));
                f.setForCidade(rs.getString("for_cidade"));
                f.setForEstado(rs.getString("for_estado"));
                f.setForCep(rs.getString("for_cep"));
                f.setForEmail(rs.getString("for_email"));
                f.setForTelefone(rs.getString("for_telefone"));

                lista.add(f);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar fornecedores: " + e.getMessage());
        }

        return lista;
    }
}
