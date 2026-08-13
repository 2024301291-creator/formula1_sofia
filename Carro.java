package avaliacao.formula1.sofia;

public class Carro {

    private int numero;
    private Piloto piloto;
    private Equipe equipe;
    private float velMax;
    private float vel;
    private boolean ligado;


    // Construtor do carro

    public Carro(int numero, Piloto piloto, Equipe equipe, float velMax, boolean ligado, float vel)
    {
        this.numero = numero;
        this.piloto = piloto;
        this.equipe = equipe;
        this.velMax = velMax;
        this.ligado = ligado;
        this.vel = vel;
    }


    // Setters;

    public void setNumero(int numero)
    {this.numero = numero;}

    public void setPiloto(Piloto piloto)
    {this.piloto = piloto;}

    public void setEquipe(Equipe equipe)
    {this.equipe = equipe;}

    public void setVelMax(float velMax)
    {this.velMax = velMax;}

    public void setVel(float vel)
    {this.vel = vel;}



    //LIGAR/DESLIGAR CARRO;

    public void OnOf(){
      if (vel == 0) // So pode ligar/desligar quando o carro está parado.
      {ligado = !ligado;}
    }

    // Getters;

    public int getNumero()
    {return numero;}

    public Piloto getPiloto()
    {return piloto;}

    public Equipe getEquipe()
    {return equipe;}

    public float getVelMax()
    {return velMax;}

    public float getVel()
    {return vel;}

    public boolean getLigado()
    {return ligado;}


    // METODOS CARRO;

    public void acelerar()
    {
        if (ligado)
        {vel += (velMax * 0.1);}

        if (vel > velMax) // Evitar exceder Maximo;
        {vel = velMax;}
        System.out.println("Velocidade: " + vel);
    }

    public void frear()
    {
        if (ligado)
        {vel -= (velMax * 0.06);}
        if (vel < 0) // Evitar começar a andar de ré;
        {vel = 0;}

        System.out.println("Velocidade: " + vel);
    }

    public void parar ()
    {   vel = 0;
        System.out.println("Velocidade: " + vel);}
}
