package dao;                               

import beans.NotaItem;                     
import conexao.Conexao;                  

import java.sql.Connection;                // Connection JDBC
import java.sql.PreparedStatement;         // PreparedStatement JDBC

/**
 * DAO apenas para operações sobre "nota_item".
 * Útil quando quiser tratar itens isoladamente (inserir, excluir, atualizar).
 */
public class NotaItemDAO {

   
    private Conexao conexao;              
    // Conexão JDBC ativa usada pelos métodos do DAO
    private final Connection conn;         

    public NotaItemDAO() {                 
       
        this.conexao = new Conexao();          // cria Conexao
        this.conn = this.conexao.getConexao(); // pega a Connection
    }

    /**
     * Insere um único item de nota.
     */
    public void inserir(NotaItem it) {     
        // SQL com placeholders (?) na ordem exata das colunas
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";         

        try {
            
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara INSERT

            // Preenche cada ? do SQL com dados do bean
            stmt.setInt(1, it.getNotaCodigo()); 
            stmt.setInt(2, it.getItemNumero()); 
            stmt.setInt(3, it.getProCodigo());   
            stmt.setInt(4, it.getQuantidade()); 
            stmt.setFloat(5, it.getPrecoItem());

          
            stmt.executeUpdate();           // grava no banco

            System.out.println("Item inserido com sucesso!"); // mensagem

        } catch (Exception ex) {            // erro geral
            // Tratativa simples de erro
            System.out.println("Erro ao inserir item: " + ex.getMessage());
        }
    }

    /**
     * Exclui um item específico (PK composta: nota_codigo + item_numero).
     */
    public void excluir(int notaCodigo, int itemNumero) { // deleta 1 item
        // Deleta exatamente a linha que corresponde à PK composta
        final String sql =
            "DELETE FROM nota_item WHERE nota_codigo = ? AND item_numero = ?"; // WHERE por PK

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara DELETE

            stmt.setInt(1, notaCodigo);  // parte 1 da PK
            stmt.setInt(2, itemNumero);  // parte 2 da PK

            // Executa o DELETE
            stmt.executeUpdate();        // apaga no banco

            System.out.println("Item excluído com sucesso!"); // mensagem

        } catch (Exception ex) {         // erro
            System.out.println("Erro ao excluir item: " + ex.getMessage());
        }
    }

    /**
     * Atualiza apenas a quantidade do item.
     */
    public void atualizarQuantidade(int notaCodigo, int itemNumero, int novaQtd) { // atualiza qtd
        // Atualiza somente a coluna quantidade para a PK composta informada
        final String sql =
            "UPDATE nota_item SET quantidade = ? WHERE nota_codigo = ? AND item_numero = ?"; // UPDATE

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara UPDATE

            stmt.setInt(1, novaQtd);      // novo valor da quantidade
            stmt.setInt(2, notaCodigo);   // parte 1 da PK
            stmt.setInt(3, itemNumero);   // parte 2 da PK

           
            stmt.executeUpdate();         // executa o UPDATE

            System.out.println("Quantidade atualizada com sucesso!"); // mensagem

        } catch (Exception ex) {          // erro
            System.out.println("Erro ao atualizar item: " + ex.getMessage());
        }
    }
}
