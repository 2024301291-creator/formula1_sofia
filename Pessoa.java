package avaliacao.formula1.sofia;

public class Pessoa {

    protected String nome;
    protected String nacio;
    protected int idade;


    public Pessoa(String nome, String nacio, int idade) {

        this.nome = nome;
        this.idade = idade;
        this.nacio = nacio;

    }
    // GETTERS

    public String getNome()
    {return nome;}

    public String getNacio()
    {return nacio;}

    public int getIdade()
    {return idade;}

    // SETTERS

    public void setNome(String nome)
    {this.nome = nome;}

    public void setIdade(int idade)
    {this.idade = idade;}

    public void setNacio(String nacio)
    {this.nacio = nacio;}

}

