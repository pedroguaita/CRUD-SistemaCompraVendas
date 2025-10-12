package dao;

import beans.Produto;     // Entidade
import conexao.Conexao;   // Fornecedor da Connection

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Produto
 * Responsável por salvar e listar produtos no banco.
 */
public class ProdutoDAO {

    private Conexao conexao;
    private final Connection conn; // Conexão JDBC ativa

    public ProdutoDAO() {
        // Abre a conexão imediatamente ao criar o DAO
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    /**
     * Insere um produto na tabela 'produto'.
     * Espera que a tabela tenha as colunas:
     *  pro_codigo(INT PK), pro_nome(VARCHAR), pro_descricao(VARCHAR),
     *  pro_preco_venda(FLOAT/DECIMAL), pro_qtd_estoque(INT)
     */
    public void inserir(Produto p) {
        final String sql =
            "INSERT INTO produto " +
            "(pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque) " +
            "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1,   p.getProCodigo());
            stmt.setString(2, p.getProNome());
            stmt.setString(3, p.getProDescricao());
            stmt.setFloat(4,  p.getProPrecoVenda());
            stmt.setInt(5,    p.getProQtdEstoque());

            stmt.executeUpdate();

        } catch (Exception ex) {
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

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Produto p = new Produto();
                p.setProCodigo(rs.getInt("pro_codigo"));
                p.setProNome(rs.getString("pro_nome"));
                p.setProDescricao(rs.getString("pro_descricao"));
                p.setProPrecoVenda(rs.getFloat("pro_preco_venda"));
                p.setProQtdEstoque(rs.getInt("pro_qtd_estoque"));

                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }
}
