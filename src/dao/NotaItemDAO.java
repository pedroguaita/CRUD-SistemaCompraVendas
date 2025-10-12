package dao;

import beans.NotaItem;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class NotaItemDAO {

    private Conexao conexao;
    private final Connection conn; // Connection ativa

    public NotaItemDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    /**
     * Insere um único item de nota.
     */
    public void inserir(NotaItem it) {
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

    /**
     * Exclui um item específico (PK composta: nota_codigo + item_numero).
     */
    public void excluir(int notaCodigo, int itemNumero) {
        final String sql =
            "DELETE FROM nota_item WHERE nota_codigo = ? AND item_numero = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, notaCodigo);
            stmt.setInt(2, itemNumero);

            stmt.executeUpdate();

            System.out.println("Item excluído com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao excluir item: " + ex.getMessage());
        }
    }

    /**
     * Atualiza apenas a quantidade do item.
     */
    public void atualizarQuantidade(int notaCodigo, int itemNumero, int novaQtd) {
        final String sql =
            "UPDATE nota_item SET quantidade = ? WHERE nota_codigo = ? AND item_numero = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, novaQtd);
            stmt.setInt(2, notaCodigo);
            stmt.setInt(3, itemNumero);

            stmt.executeUpdate();

            System.out.println("Quantidade atualizada com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao atualizar item: " + ex.getMessage());
        }
    }
}
