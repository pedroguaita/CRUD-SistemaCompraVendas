package dao;

import beans.NotaItem;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

//Classe responsável por inserir, editar e excluir itens de nota
public class NotaItemDAO {
    private Conexao conexao;   // objeto da classe Conexao
    private Connection conn;   // conexão ativa com o banco

    //Construtor - abre a conexão
    public NotaItemDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    //Método para inserir um item de nota
    public void inserir(NotaItem it) {
        String sql = "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, it.getNotaCodigo());
            stmt.setInt(2, it.getItemNumero());
            stmt.setString(3, it.getProCodigo());
            stmt.setInt(4, it.getQuantidade());
            stmt.setInt(5, it.getPrecoItem());

            // Executa o comando
            stmt.execute();
            System.out.println("Item inserido com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao inserir item: " + ex.getMessage());
        }
    }

    //Método para excluir um item específico
    public void excluir(String notaCodigo, int itemNumero) {
        String sql = "DELETE FROM nota_item WHERE nota_codigo = ? AND item_numero = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, notaCodigo);
            stmt.setInt(2, itemNumero);

            // Executa o comando DELETE
            stmt.execute();
            System.out.println("Item excluído com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao excluir item: " + ex.getMessage());
        }
    }

    //Método para atualizar a quantidade de um item
    public void atualizarQuantidade(String notaCodigo, int itemNumero, int novaQtd) {
        String sql = "UPDATE nota_item SET quantidade = ? WHERE nota_codigo = ? AND item_numero = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, novaQtd);
            stmt.setString(2, notaCodigo);
            stmt.setInt(3, itemNumero);

            // Executa o comando UPDATE
            stmt.execute();
            System.out.println("Quantidade atualizada com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao atualizar item: " + ex.getMessage());
        }
    }
}
