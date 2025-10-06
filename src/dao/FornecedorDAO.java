package dao;

import beans.Fornecedor;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

//Classe responsável por inserir fornecedores no banco
public class FornecedorDAO {
    private Conexao conexao;   // objeto da classe Conexao
    private Connection conn;   // conexão ativa com o banco

    //Construtor - abre a conexão
    public FornecedorDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    //Método para inserir fornecedor no banco
    public void inserir(Fornecedor f) {
        String sql = "INSERT INTO fornecedor (for_codigo, for_nome, for_nome_fant, for_cnpj, for_rua, for_numero, for_bairro, for_cidade, for_estado, for_cep, for_email, for_telefone) "
                   + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            //Cria um comando SQL preparado (PreparedStatement) usando a conexão (this.conn).
            //Esse comando vai usar a variável sql (que contém o INSERT).
            //Cada setString() preenche uma interrogação (?) do comando SQL, na ordem em que aparecem.
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1,  f.getForCodigo());
            stmt.setString(2,  f.getForNome());
            stmt.setString(3,  f.getForNomeFant());
            stmt.setString(4,  f.getForCnpj());
            stmt.setString(5,  f.getForRua());
            stmt.setString(6,  f.getForNumero());
            stmt.setString(7,  f.getForBairro());
            stmt.setString(8,  f.getForCidade());
            stmt.setString(9,  f.getForEstado());
            stmt.setString(10, f.getForCep());
            stmt.setString(11, f.getForEmail());
            stmt.setString(12, f.getForTelefone());

            // Executa o comando no banco
            stmt.execute();

            // Exibe mensagem no console
            System.out.println("Fornecedor inserido com sucesso!");
        } catch (Exception ex) {
            System.out.println("Erro ao inserir fornecedor: " + ex.getMessage());
        }
    }
    
    
    // Método para listar todos os fornecedores
    public List<Fornecedor> listar() {
        // Cria uma lista vazia para armazenar os fornecedores vindos do banco
        List<Fornecedor> lista = new ArrayList<>();

        // Comando SQL para buscar todos os registros da tabela fornecedor
        String sql = "SELECT * FROM fornecedor";

        try {
            // Prepara o comando SQL
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            // Executa o comando e guarda o resultado
            ResultSet rs = stmt.executeQuery();

            // Percorre cada linha do resultado
            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setForCodigo(rs.getString("for_codigo"));
                f.setForNome(rs.getString("for_nome"));
                f.setForNomeFant(rs.getString("for_nome_fant"));
                f.setForCnpj(rs.getString("for_cnpj"));
                f.setForRua(rs.getString("for_rua"));
                f.setForNumero(rs.getString("for_numero"));
                f.setForBairro(rs.getString("for_bairro"));
                f.setForCidade(rs.getString("for_cidade"));
                f.setForEstado(rs.getString("for_estado"));
                f.setForCep(rs.getString("for_cep"));
                f.setForEmail(rs.getString("for_email"));
                f.setForTelefone(rs.getString("for_telefone"));

                // Adiciona o fornecedor na lista
                lista.add(f);
            }

            // Fecha o ResultSet e o Statement
            rs.close();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao listar fornecedores: " + e.getMessage());
        }

    return lista; // Retorna a lista preenchida
}
}
