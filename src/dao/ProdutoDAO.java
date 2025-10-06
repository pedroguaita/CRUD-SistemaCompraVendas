package dao;

import beans.Produto;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

//Classe responsável por inserir produtos no banco
public class ProdutoDAO {
    private Conexao conexao;    // objeto da classe Conexao
    private Connection conn;    // conexão ativa com o banco

    //Construtor - abre a conexão
    public ProdutoDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    //Método para inserir produto no banco
    public void inserir(Produto p) {
        String sql = "INSERT INTO produto (pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque) VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, p.getProCodigo());
            stmt.setString(2, p.getProNome());
            stmt.setString(3, p.getProDescricao());
            stmt.setInt(4, p.getProPrecoVenda());
            stmt.setInt(5, p.getProQtdEstoque());

            // Executa o comando SQL
            stmt.execute();
            System.out.println("Produto inserido com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao inserir produto: " + ex.getMessage());
        }
    }
    
    public List<Produto> listar() {
    List<Produto> lista = new ArrayList<>();
    String sql = "SELECT * FROM produto";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Produto p = new Produto();
                p.setProCodigo(rs.getString("pro_codigo"));
                p.setProNome(rs.getString("pro_nome"));
                p.setProDescricao(rs.getString("pro_descricao"));
                p.setProPrecoVenda(rs.getInt("pro_preco_venda"));
                p.setProQtdEstoque(rs.getInt("pro_qtd_estoque"));
                lista.add(p);
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }
        return lista;
    }
}
