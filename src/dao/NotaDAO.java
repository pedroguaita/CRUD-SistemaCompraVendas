package dao;

import beans.Nota;
import beans.NotaItem;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

//Classe responsável por inserir notas e seus itens no banco
public class NotaDAO {
    private Conexao conexao;   // objeto da classe Conexao
    private Connection conn;   // conexão ativa com o banco

    //Construtor - abre a conexão
    public NotaDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    //Método para inserir a nota principal
    public void inserirNota(Nota n) {
        String sql = "INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao) VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, n.getNotaCodigo());
            stmt.setString(2, n.getNotaTipo());

            // Verifica se há cliente/fornecedor antes de inserir (evita erro de null)
            if (n.getCliCodigo() == null) stmt.setNull(3, java.sql.Types.VARCHAR);
            else stmt.setString(3, n.getCliCodigo());

            if (n.getForCodigo() == null) stmt.setNull(4, java.sql.Types.VARCHAR);
            else stmt.setString(4, n.getForCodigo());

            stmt.setDate(5, n.getDataEmissao());

            // Executa o comando no banco
            stmt.execute();
            System.out.println("Nota inserida com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao inserir nota: " + ex.getMessage());
        }
    }

    //Método para inserir itens da nota
    public void inserirItens(List<NotaItem> itens) {
        String sql = "INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item) VALUES (?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            // Percorre a lista de itens e adiciona cada um no lote (batch)
            for (NotaItem it : itens) {
                stmt.setString(1, it.getNotaCodigo());
                stmt.setInt(2, it.getItemNumero());
                stmt.setString(3, it.getProCodigo());
                stmt.setInt(4, it.getQuantidade());
                stmt.setInt(5, it.getPrecoItem());
                stmt.addBatch(); // adiciona à fila de execução
            }

            // Executa todos de uma vez (melhor desempenho)
            stmt.executeBatch();
            System.out.println("Itens inseridos com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao inserir itens: " + ex.getMessage());
        }
    }
}
