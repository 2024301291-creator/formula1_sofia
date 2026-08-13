package avaliacao.formula1.sofia;

public class Piloto extends Pessoa{

    private int vitorias;


    //CONSTRUTOR PILOTO

    public Piloto(String nome, String nacio, int idade, int vitorias)
    {
        super(nome, nacio, idade);
        this.vitorias = vitorias;

    }


    //GET

    public int getVitorias()
    {return vitorias;}


    //SET

    public void setVitorias(int vitorias)
    {this.vitorias = vitorias;}


        }


