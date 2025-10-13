package dao;

import beans.Nota;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class NotaDAO {

    private final Connection conn;

    public NotaDAO() {
        this.conn = new Conexao().getConexao();
    }

    // Insere o cabeçalho da nota
    public void inserirNota(Nota n) {
        String sql = "INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao) "
                   + "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, n.getNotaCodigo());      
            stmt.setString(2, n.getNotaTipo());      
            stmt.setInt(3, n.getCliCodigo());       
            stmt.setInt(4, n.getForCodigo());        
            stmt.setDate(5, n.getDataEmissao());     
            stmt.execute();                           
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir nota: " + ex.getMessage());
        }
    }
}
