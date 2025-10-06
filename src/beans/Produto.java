package beans;

//ATRIBUTOS
public class Produto {
    private String proCodigo;      // PK
    private String proNome;        // nome do produto
    private String proDescricao;   // descricao do produto
    private int proPrecoVenda;     // Preco de venda do produto
    private int proQtdEstoque;     // quantidade em estoque

    
    //Getters and setters
            
    public String getProCodigo() { 
        return proCodigo; 
    }
    
    public void setProCodigo(String proCodigo) { 
        this.proCodigo = proCodigo; 
    }
    
    public String getProNome() { 
        return proNome; 
    }
    
    public void setProNome(String proNome) { 
        this.proNome = proNome; 
    }
    
    public String getProDescricao() { 
        return proDescricao; 
    }
    
    public void setProDescricao(String proDescricao) { 
        this.proDescricao = proDescricao; 
    }
    
    public int getProPrecoVenda() { 
        return proPrecoVenda; 
    }
    
    public void setProPrecoVenda(int proPrecoVenda) {
        this.proPrecoVenda = proPrecoVenda; 
    }
    
    public int getProQtdEstoque() { 
        return proQtdEstoque; 
    }
    
    public void setProQtdEstoque(int proQtdEstoque) { 
        this.proQtdEstoque = proQtdEstoque;
    }
}
