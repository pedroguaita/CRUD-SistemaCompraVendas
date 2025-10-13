package dao;                    

import beans.Cliente;           
import conexao.Conexao;         
import java.sql.*;              // JDBC (Java Database Connectivity.) API padrão do Java para conectar, enviar comandos SQL e ler dados de bancos
import java.util.ArrayList;     // Implementação de List
import java.util.List;          // Interface List

public class ClienteDAO {       // DAO de Cliente: cuida de salvar e buscar clientes no banco

    private Conexao conexao;          // instância da classe de conexão
    private Connection conn;          // Conexão ativa com o banco

    public ClienteDAO() {             // construtor: roda quando fazemos 'new ClienteDAO()'
       
        this.conexao = new Conexao();           // cria o objeto que sabe abrir a conexão
        this.conn    = this.conexao.getConexao(); // pega a Connection aberta para usar nos métodos
    }

    /**
     * Insere um cliente na tabela 'cliente'.
     */
    public void inserir(Cliente c) {           // recebe um Cliente e grava no banco
        // Placeholders (?) na mesma ordem das colunas
        final String sql =
            "INSERT INTO cliente (" +
            "cli_codigo, cli_nome, cli_rua, cli_numero, " +
            "cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone" +
            ") VALUES (?,?,?,?,?,?,?,?,?,?)";  // 10 valores para 10 colunas

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara o comando SQL

            stmt.setInt(1,  c.getCliCodigo());      // PK (INT)
            stmt.setString(2, c.getCliNome());      
            stmt.setString(3, c.getCliRua());       
            stmt.setInt(4,  c.getCliNumero());      
            stmt.setString(5, c.getCliBairro());    
            stmt.setString(6, c.getCliCidade());    
            stmt.setString(7, c.getCliEstado());    
            stmt.setString(8, c.getCliCep());     
            stmt.setString(9, c.getCliEmail());     
            stmt.setString(10, c.getCliTelefone()); 

            stmt.execute();                         // executa o INSERT no banco

        } catch (Exception e) {                     // se algo der errado, cai aqui
            System.out.println("Erro ao inserir cliente: " + e.getMessage()); // imprime o erro
        }
    }

    /**
    * Retorna todos os clientes cadastrados.
     * @return 
    */
   public List<Cliente> listar() {                  // devolve uma lista com todos os clientes
       // Lista que será preenchida com os objetos Cliente vindos do banco
       List<Cliente> lista = new ArrayList<>();     // começa vazia

       // Comando SQL: seleciona as colunas da tabela cliente, ordenando pelo código
       final String sql =
           "SELECT cli_codigo, cli_nome, cli_rua, cli_numero, " +
           "       cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone " +
           "FROM cliente ORDER BY cli_codigo";      // ordena pelo código

       try {
           // Cria um PreparedStatement a partir da conexão já aberta (this.conn)
           // Repare que passamos a string 'sql' definida acima
           PreparedStatement stmt = this.conn.prepareStatement(sql); // prepara o SELECT

           // Executa o SELECT
           ResultSet rs = stmt.executeQuery();      

           // Percorre cada linha do ResultSet (enquanto houver próximo registro)
           while (rs.next()) {                       
               
               // Cria um bean Cliente e preenche com os dados da linha atual
               Cliente c = new Cliente();            // novo objeto Cliente
               c.setCliCodigo(rs.getInt("cli_codigo"));    
               c.setCliNome(rs.getString("cli_nome"));      
               c.setCliRua(rs.getString("cli_rua"));       
               c.setCliNumero(rs.getInt("cli_numero"));     
               c.setCliBairro(rs.getString("cli_bairro"));  
               c.setCliCidade(rs.getString("cli_cidade")); 
               c.setCliEstado(rs.getString("cli_estado"));  
               c.setCliCep(rs.getString("cli_cep"));        
               c.setCliEmail(rs.getString("cli_email"));    
               c.setCliTelefone(rs.getString("cli_telefone")); 

               // Adiciona o cliente preenchido à lista de retorno
               lista.add(c);                         // guarda na lista
           }

       } catch (Exception e) {                       // se der erro no SELECT
           // Em caso de erro (SQL, conexão, etc.), registra a mensagem no console
           System.out.println("Erro ao listar clientes: " + e.getMessage());
       }

       // Devolve a lista (vazia se não havia registros ou se ocorreu erro)
       return lista;                                 // retorna a lista final
   }

}
