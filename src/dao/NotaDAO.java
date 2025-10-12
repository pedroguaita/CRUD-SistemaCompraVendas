package dao;

import beans.Nota;
import beans.NotaItem;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;

/**
 * DAO de Nota e cadastro de Itens 
 * Usado pelas telas de Nota de Entrada/Saída.
 */
public class NotaDAO {

    private Conexao conexao;
    private final Connection conn; // Connection ativa

    public NotaDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    /**
     * Insere a nota (cabeçalho) na tabela "nota".
     */
    public void inserirNota(Nota n) {
        final String sql =
            "INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao) " +
            "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, n.getNotaCodigo());
            stmt.setString(2, n.getNotaTipo());

            if (n.getCliCodigo() == null) {
                stmt.setNull(3, Types.INTEGER);
            } else {
                stmt.setInt(3, n.getCliCodigo());
            }

            if (n.getForCodigo() == null) {
                stmt.setNull(4, Types.INTEGER);
            } else {
                stmt.setInt(4, n.getForCodigo());
            }

            stmt.setDate(5, n.getDataEmissao());

            stmt.executeUpdate();

            System.out.println("Nota inserida com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao inserir nota: " + ex.getMessage());
        }
    }

   
    public void inserirItens(List<NotaItem> itens) {
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            for (NotaItem it : itens) {
                stmt.setInt(1, it.getNotaCodigo());
                stmt.setInt(2, it.getItemNumero());
                stmt.setInt(3, it.getProCodigo());
                stmt.setInt(4, it.getQuantidade());
                stmt.setFloat(5, it.getPrecoItem());
                stmt.addBatch();
            }

            stmt.executeBatch();

            System.out.println("Itens inseridos com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao inserir itens: " + ex.getMessage());
        }
    }

  
    public void inserirItem(NotaItem it) {
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, it.getNotaCodigo());
            stmt.setInt(2, it.getItemNumero());
            stmt.setInt(3, it.getProCodigo());
            stmt.setInt(4, it.getQuantidade());
            stmt.setFloat(5, it.getPrecoItem());

            stmt.executeUpdate();

            System.out.println("Item inserido com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao inserir item: " + ex.getMessage());
        }
    }
}
