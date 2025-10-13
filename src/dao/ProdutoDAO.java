package dao;                             

import beans.Produto;    
import conexao.Conexao;   

import java.sql.*;        // JDBC
import java.util.ArrayList; // lista concreta
import java.util.List;      // interface lista

/**
 * DAO de Produto
 * Responsável por salvar e listar produtos no banco.
 */
public class ProdutoDAO {

    
    private Conexao conexao;          
    
    private final Connection conn;     // Connection para executar SQL

    public ProdutoDAO() {           
        
        this.conexao = new Conexao();              // cria Conexao
        this.conn = this.conexao.getConexao(); // DriverManager.getConnection(...) lá na classe Conexao
    }

    /**
     * Insere um produto na tabela 'produto'.
     * Espera que a tabela tenha as colunas:
     *  pro_codigo(INT PK), pro_nome(VARCHAR), pro_descricao(VARCHAR),
     *  pro_preco_venda(FLOAT/DECIMAL), pro_qtd_estoque(INT)
     */
    public void inserir(Produto p) {   
        // Comando SQL com placeholders (?) na mesma ordem dos campos
        final String sql =
            "INSERT INTO produto " +
            "(pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque) " +
            "VALUES (?,?,?,?,?)";      // 5 valores

        try {
            
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara INSERT

            // Preenche cada ? com um atributo do bean Produto (na ordem)
            stmt.setInt(1,    p.getProCodigo());     
            stmt.setString(2, p.getProNome());        
            stmt.setString(3, p.getProDescricao());   
            stmt.setFloat(4,  p.getProPrecoVenda());  
            stmt.setInt(5,    p.getProQtdEstoque()); 

           
            stmt.executeUpdate();                     // grava no banco

        } catch (Exception ex) {                      // se der erro
            // Tratativa simples: loga a mensagem de erro
            System.out.println("Erro ao inserir produto: " + ex.getMessage());
        }
    }

    /**
     * Retorna todos os produtos da tabela, em uma lista de beans.
     */
    public List<Produto> listar() {    // lê todos os produtos
        // Lista que será populada com os resultados do SELECT
        List<Produto> lista = new ArrayList<>(); // começa vazia

        // SELECT explícito das colunas, ordenando pelo código
        final String sql =
            "SELECT pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque " +
            "FROM produto ORDER BY pro_codigo"; // ordena por código

        try {
            // Prepara e executa o SELECT
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara
            ResultSet rs = stmt.executeQuery(); // Cursor sobre as linhas retornadas

            // Percorre cada linha do ResultSet e transforma em um bean Produto
            while (rs.next()) {                       // loop nas linhas
                Produto p = new Produto();            // cria bean
                p.setProCodigo(rs.getInt("pro_codigo"));
                p.setProNome(rs.getString("pro_nome"));
                p.setProDescricao(rs.getString("pro_descricao"));
                p.setProPrecoVenda(rs.getFloat("pro_preco_venda"));
                p.setProQtdEstoque(rs.getInt("pro_qtd_estoque"));

                // Adiciona o bean preenchido na lista de retorno
                lista.add(p);                         // guarda na lista
            }
        } catch (Exception e) {                       // erro no SELECT
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        // Entrega a lista (vazia se deu erro)
        return lista;                                  // retorna a lista final
    }
}
