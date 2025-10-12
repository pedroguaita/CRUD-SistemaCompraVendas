package beans;

public class Produto {
    private int   proCodigo;        
    private String proNome;
    private String proDescricao;
    private float  proPrecoVenda;
    private int    proQtdEstoque;

    public int getProCodigo() { 
        return proCodigo; 
    }
    public void setProCodigo(int proCodigo) { 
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

    public float getProPrecoVenda() { 
        return proPrecoVenda; 
    }
    public void setProPrecoVenda(float proPrecoVenda) { 
        this.proPrecoVenda = proPrecoVenda; 
    }

    public int getProQtdEstoque() { 
        return proQtdEstoque; 
    }
    public void setProQtdEstoque(int proQtdEstoque) { 
        this.proQtdEstoque = proQtdEstoque; 
    }
}
