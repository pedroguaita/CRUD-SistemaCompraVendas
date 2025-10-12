package dao;

import beans.Produto;     // Entidade
import conexao.Conexao;   // Fornecedor da Connection

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Produto
 * Responsável por salvar e listar produtos no banco (MySQL).
 */
public class ProdutoDAO {

    private final Connection conn; // Conexão JDBC ativa

    public ProdutoDAO() {
        // Abre a conexão imediatamente ao criar o DAO
        this.conn = new Conexao().getConexao();
    }

    /**
     * Insere um produto na tabela 'produto'.
     * Espera que a tabela tenha as colunas:
     *  pro_codigo(INT PK), pro_nome(VARCHAR), pro_descricao(VARCHAR),
     *  pro_preco_venda(FLOAT/DECIMAL), pro_qtd_estoque(INT)
     */
    public void inserir(Produto p) {
        // SQL com placeholders (?) na mesma ordem dos campos
        final String sql =
            "INSERT INTO produto " +
            "(pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque) " +
            "VALUES (?,?,?,?,?)";

        // try-with-resources fecha o PreparedStatement sozinho
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Vincula cada parâmetro ao respectivo tipo/posição
            stmt.setInt(1,   p.getProCodigo());      // INT (agora já é int no bean)
            stmt.setString(2, p.getProNome());       // VARCHAR
            stmt.setString(3, p.getProDescricao());  // VARCHAR
            stmt.setFloat(4,  p.getProPrecoVenda()); // FLOAT/DECIMAL
            stmt.setInt(5,    p.getProQtdEstoque()); // INT

            // Executa o INSERT (use executeUpdate para DML)
            stmt.executeUpdate();

        } catch (Exception ex) {
            // Loga o erro no console (você pode trocar por JOptionPane, logger, etc.)
            System.out.println("Erro ao inserir produto: " + ex.getMessage());
        }
    }

    /**
     * Retorna todos os produtos da tabela, em uma lista de beans.
     */
    public List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();

        final String sql =
            "SELECT pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque " +
            "FROM produto ORDER BY pro_codigo";

        // Abre o statement e o resultset no try-with-resources
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Converte cada linha do ResultSet em um Produto
            while (rs.next()) {
                Produto p = new Produto();
                p.setProCodigo(rs.getInt("pro_codigo"));             // INT -> int
                p.setProNome(rs.getString("pro_nome"));              // VARCHAR
                p.setProDescricao(rs.getString("pro_descricao"));    // VARCHAR
                p.setProPrecoVenda(rs.getFloat("pro_preco_venda"));  // FLOAT/DECIMAL
                p.setProQtdEstoque(rs.getInt("pro_qtd_estoque"));    // INT

                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }
}
