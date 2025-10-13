package dao;

import beans.NotaItem;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class NotaItemDAO {

    private final Connection conn;

    public NotaItemDAO() {
        this.conn = new Conexao().getConexao();
    }

    public void inserir(NotaItem it) {
        String sql = "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) "
                   + "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, it.getNotaCodigo());   
            stmt.setInt(2, it.getItemNumero());  
            stmt.setInt(3, it.getProCodigo());   
            stmt.setInt(4, it.getQuantidade());  
            stmt.setFloat(5, it.getPrecoItem());  
            stmt.execute();                       
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir item: " + ex.getMessage());
        }
    }
}
