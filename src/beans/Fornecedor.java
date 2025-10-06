package beans;

//ATRIBUTOS
public class Fornecedor {
    private String forCodigo;    // PK
    private String forNome;      // nome
    private String forNomeFant;  // nome fantasia
    private String forCnpj;      // CNPJ
    private String forRua;       // rua
    private String forNumero;    // numero
    private String forBairro;    // bairro
    private String forCidade;    // cidade
    private String forEstado;    // estado
    private String forCep;       // cep
    private String forEmail;     // email
    private String forTelefone;  // telefone

    //Getters and setters
    public String getForCodigo() { 
        return forCodigo; 
    }
    public void setForCodigo(String forCodigo) { 
        this.forCodigo = forCodigo; 
    }

    public String getForNome() { 
        return forNome; 
    }
    public void setForNome(String forNome) {
        this.forNome = forNome; 
    }

    public String getForNomeFant() {
        return forNomeFant; 
    }
    public void setForNomeFant(String forNomeFant) { 
        this.forNomeFant = forNomeFant; 
    }

    public String getForCnpj() { 
        return forCnpj; 
    }
    public void setForCnpj(String forCnpj) { 
        this.forCnpj = forCnpj; 
    }

    public String getForRua() { 
        return forRua; 
    }
    public void setForRua(String forRua) { 
        this.forRua = forRua; 
    }

    public String getForNumero() {
        return forNumero;
    }
    public void setForNumero(String forNumero) { 
        this.forNumero = forNumero;
    }

    public String getForBairro() { 
        return forBairro;
    }
    public void setForBairro(String forBairro) { 
        this.forBairro = forBairro; 
    }

    public String getForCidade() { 
        return forCidade; 
    }
    public void setForCidade(String forCidade) { 
        this.forCidade = forCidade; 
    }

    public String getForEstado() { 
        return forEstado; 
    }
    public void setForEstado(String forEstado) {
        this.forEstado = forEstado;
    }

    public String getForCep() { 
        return forCep; 
    }
    public void setForCep(String forCep) { 
        this.forCep = forCep; 
    }

    public String getForEmail() { 
        return forEmail; 
    }
    public void setForEmail(String forEmail) { 
        this.forEmail = forEmail; 
    }

    public String getForTelefone() { 
        return forTelefone; 
    }
    public void setForTelefone(String forTelefone) { 
        this.forTelefone = forTelefone; 
    }
}
