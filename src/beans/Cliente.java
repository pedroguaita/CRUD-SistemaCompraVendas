package beans;

//ATRIBUTOS
public class Cliente {
    private String cliCodigo;    // PK
    private String cliNome;      // nome do cliente
    private String cliRua;       // rua
    private String cliNumero;    // numero
    private String cliBairro;    // bairro
    private String cliCidade;    // cidade
    private String cliEstado;    // estado
    private String cliCep;       // cep
    private String cliEmail;     // email
    private String cliTelefone;  // telefone

    //Getters and setters
    public String getCliCodigo() { 
        return cliCodigo;
    } 
    public void setCliCodigo(String cliCodigo) { 
        this.cliCodigo = cliCodigo;
    } 

    public String getCliNome() { 
        return cliNome;
    } 
    public void setCliNome(String cliNome) { 
        this.cliNome = cliNome;
    } 

    public String getCliRua() { 
        return cliRua;
    } 
    public void setCliRua(String cliRua) { 
        this.cliRua = cliRua;
    } 

    public String getCliNumero() { 
        return cliNumero;
    } 
    public void setCliNumero(String cliNumero) { 
        this.cliNumero = cliNumero;
    } 

    public String getCliBairro() { 
        return cliBairro;
    } 
    public void setCliBairro(String cliBairro) {
        this.cliBairro = cliBairro;
    } 

    public String getCliCidade() { 
        return cliCidade;
    } 
    public void setCliCidade(String cliCidade) { 
        this.cliCidade = cliCidade;
    } 

    public String getCliEstado() { 
        return cliEstado; 
    }
    public void setCliEstado(String cliEstado) { 
        this.cliEstado = cliEstado; 
    }

    public String getCliCep() { 
        return cliCep; 
    }
    public void setCliCep(String cliCep) { 
        this.cliCep = cliCep; 
    }

    public String getCliEmail() { 
        return cliEmail; 
    }
    public void setCliEmail(String cliEmail) {
        this.cliEmail = cliEmail;
    }

    public String getCliTelefone() { 
        return cliTelefone; 
    }
    public void setCliTelefone(String cliTelefone) { 
        this.cliTelefone = cliTelefone; 
    }
}
