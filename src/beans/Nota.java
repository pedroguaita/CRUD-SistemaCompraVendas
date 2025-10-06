package beans;

import java.sql.Date;

//ATRIBUTOS
public class Nota {
    private String notaCodigo;   // PK
    private String notaTipo;     // tipo da nota (ENTRADA/SAIDA)
    private String cliCodigo;    // codigo do cliente
    private String forCodigo;    // codigo do fornecedor
    private Date dataEmissao;    // data da emissão

    //Getters and setters
    public String getNotaCodigo() { 
        return notaCodigo; 
    }
    public void setNotaCodigo(String notaCodigo) { 
        this.notaCodigo = notaCodigo; 
    }

    public String getNotaTipo() { 
        return notaTipo;
    }
    public void setNotaTipo(String notaTipo) {
        this.notaTipo = notaTipo; 
    }

    public String getCliCodigo() { 
        return cliCodigo; 
    }
    public void setCliCodigo(String cliCodigo) {
        this.cliCodigo = cliCodigo; 
    }

    public String getForCodigo() { 
        return forCodigo; 
    }
    public void setForCodigo(String forCodigo) { 
        this.forCodigo = forCodigo; 
    }

    public Date getDataEmissao() { 
        return dataEmissao; 
    }
    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao; 
    }
}
