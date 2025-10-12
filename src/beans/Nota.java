package beans;

// ATRIBUTOS DA NOTA
public class Nota {
    private int notaCodigo;          // PK 
    private String notaTipo;         // Tipo da nota 
    private Integer cliCodigo;       // FK cliente 
    private Integer forCodigo;       // FK fornecedor 
    private java.sql.Date dataEmissao; // Data de emissão ->conversao de string para data

    // Getters e Setters
    public int getNotaCodigo() { 
        return notaCodigo; 
    }
    public void setNotaCodigo(int notaCodigo) { 
        this.notaCodigo = notaCodigo; 
    }

    public String getNotaTipo() { 
        return notaTipo; 
    }
    public void setNotaTipo(String notaTipo) { 
        this.notaTipo = notaTipo; 
    }

    public Integer getCliCodigo() { 
        return cliCodigo; 
    }
    public void setCliCodigo(Integer cliCodigo) { 
        this.cliCodigo = cliCodigo; 
    }

    public Integer getForCodigo() { 
        return forCodigo; 
    }
    public void setForCodigo(Integer forCodigo) { 
        this.forCodigo = forCodigo; 
    }

    public java.sql.Date getDataEmissao() { 
        return dataEmissao; 
    }
    public void setDataEmissao(java.sql.Date dataEmissao) { 
        this.dataEmissao = dataEmissao; 
    }
}
