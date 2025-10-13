package dao;

import beans.Produto;          
import conexao.Conexao;        

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    private final Connection conn; 

    public ProdutoDAO() {
        this.conn = new Conexao().getConexao();
    }

 
    public void inserir(Produto p) {
        String sql = "INSERT INTO produto (pro_codigo, pro_nome, pro_descricao, "
                   + "pro_preco_venda, pro_qtd_estoque) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1,    p.getProCodigo());
            stmt.setString(2, p.getProNome());
            stmt.setString(3, p.getProDescricao());
            stmt.setFloat(4,  p.getProPrecoVenda());
            stmt.setInt(5,    p.getProQtdEstoque());

            stmt.execute();
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir produto: " + ex.getMessage());
        }
    }

    public List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT pro_codigo, pro_nome, pro_descricao, "
                   + "pro_preco_venda, pro_qtd_estoque "
                   + "FROM produto ORDER BY pro_codigo";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            // transforma as linhas em objetos Produto
            while (rs.next()) {
                Produto p = new Produto();
                p.setProCodigo(rs.getInt("pro_codigo"));
                p.setProNome(rs.getString("pro_nome"));
                p.setProDescricao(rs.getString("pro_descricao"));
                p.setProPrecoVenda(rs.getFloat("pro_preco_venda"));
                p.setProQtdEstoque(rs.getInt("pro_qtd_estoque"));
                lista.add(p);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar produtos: " + ex.getMessage());
        }

        return lista;
    }
}
