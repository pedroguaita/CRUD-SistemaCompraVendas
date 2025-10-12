package dao;

import beans.Nota;
import beans.NotaItem;
import conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;

/**
 * DAO de Nota (cabeçalho) e cadastro de Itens (em batch).
 * Usado pelas telas de Nota de Entrada/Saída.
 */
public class NotaDAO {

    private final Connection conn; // Connection ativa

    public NotaDAO() {
        this.conn = new Conexao().getConexao();
    }

    /**
     * Insere a nota (cabeçalho) na tabela "nota".
     * cli_codigo e for_codigo podem ser NULL dependendo do tipo (E/S).
     */
    public void inserirNota(Nota n) {
        final String sql =
            "INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao) " +
            "VALUES (?,?,?,?,?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 1) PK
            stmt.setInt(1, n.getNotaCodigo());

            // 2) Tipo (ex.: 'E' entrada, 'S' saída)
            stmt.setString(2, n.getNotaTipo());

            // 3) Cliente (pode ser nulo)
            if (n.getCliCodigo() == null) {
                stmt.setNull(3, Types.INTEGER);
            } else {
                stmt.setInt(3, n.getCliCodigo());
            }

            // 4) Fornecedor (pode ser nulo)
            if (n.getForCodigo() == null) {
                stmt.setNull(4, Types.INTEGER);
            } else {
                stmt.setInt(4, n.getForCodigo());
            }

            // 5) Data (java.sql.Date)
            stmt.setDate(5, n.getDataEmissao());

            stmt.executeUpdate();

            System.out.println("Nota inserida com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao inserir nota: " + ex.getMessage());
        }
    }

    /**
     * Insere vários itens de uma vez (batch).
     * Melhora performance quando a nota tem muitos itens.
     */
    public void inserirItens(List<NotaItem> itens) {
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Para cada item, parametrize e adicione ao batch
            for (NotaItem it : itens) {
                stmt.setInt(1, it.getNotaCodigo());
                stmt.setInt(2, it.getItemNumero());
                stmt.setInt(3, it.getProCodigo());
                stmt.setInt(4, it.getQuantidade());
                stmt.setFloat(5, it.getPrecoItem());
                stmt.addBatch();
            }

            // Envia todos de uma vez
            stmt.executeBatch();

            System.out.println("Itens inseridos com sucesso!");

        } catch (Exception ex) {
            System.out.println("Erro ao inserir itens: " + ex.getMessage());
        }
    }

    /**
     * Atalho para inserir um único item (quando não se usa batch).
     */
    public void inserirItem(NotaItem it) {
        final String sql =
            "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) " +
            "VALUES (?,?,?,?,?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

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
