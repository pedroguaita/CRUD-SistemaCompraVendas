package dao;                         

import beans.Fornecedor;           
import conexao.Conexao;             

import java.sql.Connection;         // conexão JDBC
import java.sql.PreparedStatement;  // comando SQL pré-compilado
import java.sql.ResultSet;          // resultado de SELECT
import java.util.ArrayList;         // Lista concreta
import java.util.List;              // Interface de lista

/**
 * DAO de Fornecedor
 * Responsável por inserir e listar fornecedores.
 */
public class FornecedorDAO {

   
    private Conexao conexao;              
    // Conexão JDBC ativa que será usada pelos métodos do DAO
    private final Connection conn;       

    public FornecedorDAO() {              
        
        this.conexao = new Conexao();         // cria Conexao
        this.conn = this.conexao.getConexao(); // pega a Connection pronta
    }

    /**
     * Insere um fornecedor.
     */
    public void inserir(Fornecedor f) {   // grava um fornecedor no banco
        // SQL com placeholders (?) na mesma ordem das colunas
        final String sql =
            "INSERT INTO fornecedor (" +
            " for_codigo, for_nome, for_nome_fant, for_cnpj, " +
            " for_rua, for_numero, for_bairro, for_cidade, " +
            " for_estado, for_cep, for_email, for_telefone" +
            ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"; // 12 valores

        try {
            // Prepara o comando para evitar SQL injection e permitir bind de parâmetros
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara o INSERT

            // Preenche cada ? do SQL com o valor do bean (na ordem!)
            stmt.setInt(1,    f.getForCodigo());   
            stmt.setString(2, f.getForNome());     
            stmt.setString(3, f.getForNomeFant()); 
            stmt.setString(4, f.getForCnpj());   
            stmt.setString(5, f.getForRua());      
            stmt.setInt(6,    f.getForNumero());  
            stmt.setString(7, f.getForBairro());   
            stmt.setString(8, f.getForCidade());  
            stmt.setString(9, f.getForEstado());   
            stmt.setString(10, f.getForCep());     
            stmt.setString(11, f.getForEmail());   
            stmt.setString(12, f.getForTelefone()); 

            
            stmt.execute();                        // executa o INSERT

        } catch (Exception ex) {                   // se der erro
            // Em caso de erro (SQL, conexão, etc.), log simples no console
            System.out.println("Erro ao inserir fornecedor: " + ex.getMessage());
        }
    }

    /**
     * Lista todos os fornecedores.
     * @return 
     */
    public List<Fornecedor> listar() {             // lê todos os fornecedores
        // Lista que será retornada preenchida com os fornecedores do banco
        List<Fornecedor> lista = new ArrayList<>(); // começa vazia

        // SELECT das colunas a serem exibir, ordenando por código
        final String sql =
            "SELECT for_codigo, for_nome, for_nome_fant, for_cnpj, " +
            "       for_rua, for_numero, for_bairro, for_cidade, " +
            "       for_estado, for_cep, for_email, for_telefone " +
            "FROM fornecedor ORDER BY for_codigo"; // ordena pelo código

        try {
            // Prepara e executa o SELECT; o resultado vem no ResultSet (uma “tabela” em memória)
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara
            ResultSet rs = stmt.executeQuery();                       // executa

            // Percorre cada linha do ResultSet e mapeia para um bean Fornecedor
            while (rs.next()) {                   
                Fornecedor f = new Fornecedor();    

                f.setForCodigo(rs.getInt("for_codigo"));
                f.setForNome(rs.getString("for_nome"));
                f.setForNomeFant(rs.getString("for_nome_fant"));
                f.setForCnpj(rs.getString("for_cnpj"));
                f.setForRua(rs.getString("for_rua"));
                f.setForNumero(rs.getInt("for_numero"));
                f.setForBairro(rs.getString("for_bairro"));
                f.setForCidade(rs.getString("for_cidade"));
                f.setForEstado(rs.getString("for_estado"));
                f.setForCep(rs.getString("for_cep"));
                f.setForEmail(rs.getString("for_email"));
                f.setForTelefone(rs.getString("for_telefone"));

                // Adiciona o bean preenchido à lista de retorno
                lista.add(f);                       // guarda na lista
            }

        } catch (Exception e) {                     // erro de SQL/conexão/etc
            // Tratativa simples de erro
            System.out.println("Erro ao listar fornecedores: " + e.getMessage());
        }

        // Devolve a lista (vazia se não encontrou registros ou ocorreu erro)
        return lista;                               // retorna a lista final
    }
}
