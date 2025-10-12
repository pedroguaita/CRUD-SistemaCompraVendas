
package classeprincipal;

/**
 *
 * @author pedro
 */

// pacote opcional: app (ou deixe sem package)
import conexao.Conexao;

public class JavaBD {
    public static void main(String[] args) {
        Conexao c = new Conexao();   // cria o “objeto da classe Conexao”
        c.getConexao();              // chama o método getConexao() 
    }
}

