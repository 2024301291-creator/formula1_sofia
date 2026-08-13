package avaliacao.formula1.sofia;

import java.util.ArrayList;

public class Equipe {

    private String nome;
    private String anoFund;
    private ArrayList<Patrocinador> sponsor;

    //CONSTRUTOR EQUIPE

    public Equipe(String nome, String anoFund, ArrayList<Patrocinador> sponsor)
    {
        this.nome = nome;
        this.anoFund = anoFund;
        this.sponsor = sponsor;

    }


    // GETTETRS

    public String getNome()
    {return nome;}

    public String getAnoFund()
    {return anoFund;}

    public ArrayList<Patrocinador> getSponsor()
    {return sponsor;}

    // SETTERS

    public void setNome(String nome)
    {this.nome = nome;}

    public void setAnoFund(String anoFund)
    {this.anoFund = anoFund;}

    public void setNome(ArrayList<Patrocinador> sponsor)
    {this.sponsor = sponsor;}


}

