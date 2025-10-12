package beans;

// ATRIBUTOS DO ITEM DA NOTA
public class NotaItem {
    private int notaCodigo;     // Parte da PK composta 
    private int itemNumero;     // Parte da PK composta 
    private int proCodigo;      // Produto 
    private int quantidade;     // Quantidade 
    private float precoItem;    // Preço do item 

    // Getters e Setters
    public int getNotaCodigo() { 
        return notaCodigo;
    }
    public void setNotaCodigo(int notaCodigo) { 
        this.notaCodigo = notaCodigo; 
    }

    public int getItemNumero() { 
        return itemNumero; 
    }
    public void setItemNumero(int itemNumero) { 
        this.itemNumero = itemNumero; 
    }

    public int getProCodigo() { 
        return proCodigo; 
    }
    public void setProCodigo(int proCodigo) { 
        this.proCodigo = proCodigo; 
    }

    public int getQuantidade() {
        return quantidade; 
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade; 
    }

    public float getPrecoItem() { 
        return precoItem; 
    }
    public void setPrecoItem(float precoItem) {
        this.precoItem = precoItem; }
}
