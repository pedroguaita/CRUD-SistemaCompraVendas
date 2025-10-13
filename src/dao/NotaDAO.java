package dao;                         
import beans.Nota;                    
import beans.NotaItem;                
import conexao.Conexao;              

import java.sql.Connection;           // conexão JDBC
import java.sql.PreparedStatement;    // comando SQL preparado
import java.sql.Types;                // tipos SQL (para setNull)
import java.util.List;                // interface de lista

/**
 * DAO de Nota e cadastro de Itens 
 * Usado pelas telas de Nota de Entrada/Saída.
 */
public class NotaDAO {

   
    private Conexao conexao;          
    // Conexão JDBC ativa utilizada pelos métodos do DAO
    private final Connection conn;    

    public NotaDAO() {             
     
        this.conexao = new Conexao();         // cria Conexao
        this.conn = this.conexao.getConexao(); // pega a Connection
    }

    /**
     * Insere a nota na tabela "nota".
     */
    public void inserirNota(Nota n) { 
        // SQL com placeholders (?) na ordem dos campos
        final String sql =
            "INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao) " +
            "VALUES (?,?,?,?,?)";    

        try {
            // Prepara o comando para bind seguro dos valores
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara INSERT

            // 1) PK da nota
            stmt.setInt(1, n.getNotaCodigo());
            // 2) Tipo da nota (ENTRADA/SAIDA)
            stmt.setString(2, n.getNotaTipo());

            // 3) FK de cliente pode ser nula (por exemplo, em ENTRADA)
            if (n.getCliCodigo() == null) {
                // setNull usa Types.INTEGER para indicar tipo da coluna
                stmt.setNull(3, Types.INTEGER);
            } else {
                stmt.setInt(3, n.getCliCodigo());
            }

            // 4) FK de fornecedor pode ser nula (por exemplo, em SAIDA)
            if (n.getForCodigo() == null) {
                stmt.setNull(4, Types.INTEGER);
            } else {
                stmt.setInt(4, n.getForCodigo());
            }

            // 5) Data de emissão (java.sql.Date)
            stmt.setDate(5, n.getDataEmissao());

            // Executa o INSERT do cabeçalho
            stmt.executeUpdate();     // grava no banco

            System.out.println("Nota inserida com sucesso!"); // mensagem simples

        } catch (Exception ex) {      // se der erro
            // Tratativa simples de erro
            System.out.println("Erro ao inserir nota: " + ex.getMessage());
        }
    }

    /**
     * Insere uma lista de itens de nota em batch (melhor performance).
     */
    public void inserirItens(List<NotaItem> itens) {     // grava vários itens
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";                        

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql); 

            // Para cada item recebido, preenche os ?
            for (NotaItem it : itens) {
                stmt.setInt(1, it.getNotaCodigo());  
                stmt.setInt(2, it.getItemNumero());  
                stmt.setInt(3, it.getProCodigo());   
                stmt.setInt(4, it.getQuantidade());
                stmt.setFloat(5, it.getPrecoItem()); 
            }

            
            stmt.execute();                          // envia ao banco

            System.out.println("Itens inseridos com sucesso!"); // mensagem

        } catch (Exception ex) {                     // erro geral
            System.out.println("Erro ao inserir itens: " + ex.getMessage());
        }
    }

    /**
     * Insere um único item (quando não usar o batch acima).
     */
    public void inserirItem(NotaItem it) {          // grava 1 item
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";                  

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara

            stmt.setInt(1, it.getNotaCodigo());
            stmt.setInt(2, it.getItemNumero());
            stmt.setInt(3, it.getProCodigo());
            stmt.setInt(4, it.getQuantidade());
            stmt.setFloat(5, it.getPrecoItem());

            
            stmt.execute();                         // executa o INSERT

            System.out.println("Item inserido com sucesso!"); // mensagem

        } catch (Exception ex) {                    // erro
            System.out.println("Erro ao inserir item: " + ex.getMessage());
        }
    }
}
