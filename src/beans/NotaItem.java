package beans;

//ATRIBUTOS
public class NotaItem {
    private String notaCodigo;   // PK composta
    private int itemNumero;      // número do item
    private String proCodigo;    // código do produto
    private int quantidade;      // quantidade vendida/comprada
    private int precoItem;       // preço unitário

    //Getters and setters
    public String getNotaCodigo() { 
        return notaCodigo; 
    }
    public void setNotaCodigo(String notaCodigo) { 
        this.notaCodigo = notaCodigo; 
    }

    public int getItemNumero() { 
        return itemNumero; 
    }
    public void setItemNumero(int itemNumero) { 
        this.itemNumero = itemNumero; 
    }

    public String getProCodigo() { 
        return proCodigo; 
    }
    public void setProCodigo(String proCodigo) { 
        this.proCodigo = proCodigo; 
    }

    public int getQuantidade() {
        return quantidade; 
    }
    public void setQuantidade(int quantidade) { 
        this.quantidade = quantidade; 
    }

    public int getPrecoItem() { 
        return precoItem; 
    }
    public void setPrecoItem(int precoItem) { 
        this.precoItem = precoItem; 
    }
}

