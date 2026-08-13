package avaliacao.formula1.sofia;

public class Enge extends Pessoa{

    private Piloto piloto;

   //CONSTRUTOR

    public Enge(String nome, String nacio, int idade, Piloto piloto)
    {
        super(nome,nacio,idade);
        this.piloto = piloto;
    }


    //GET

    public Piloto getPiloto()
    {return piloto;}

    //SET

    public void setPiloto()
    {this.piloto = piloto;}


}


