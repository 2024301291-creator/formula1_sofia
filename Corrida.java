package avaliacao.formula1.sofia;

import java.util.ArrayList;
import java.util.Scanner;

public class Corrida {

    public static void main(String[] args) {
         boolean A =  true;
         int input;

        // CRIANDO PILOTOS
        Piloto stari = new Piloto("Starina","Makinet",3,3);

        // CRIANDO ENGENHEIROS

        Enge peppy = new Enge("Peppy","Makinet",21, stari);

         // CRIANDO PATROCINADORES

        Patrocinador asura = new Patrocinador("Asura Povi", 1450.50);

        Patrocinador arki = new Patrocinador("Arki", 230.52);

        Patrocinador susuma = new Patrocinador("Susuma", 530.88);


        // PATROCINADORES CHROMA
        ArrayList<Patrocinador> patroChroma = new ArrayList<Patrocinador>();
        patroChroma.add(asura);
        patroChroma.add(arki);
        patroChroma.add(susuma);
        



        // CRIANDO EQUIPE

        Equipe chroma = new Equipe("Chroma","2022", patroChroma);

        // CRIANDO O CARRO
         Carro estrela = new Carro(13,stari,chroma, 130.35F,false,0);

         Scanner s = new Scanner(System.in);

         do{
             // INTERFACE DE COMANDOS
             System.out.println("Digite um comando. \n 0 - Dados Gerais;  1 - Ligar/Desligar;  2 - Acelerar;  3 - Frear; 4 - Parar; \n \n Digite (-1) para encerrar");

            input = s.nextInt();

            switch(input){

                case (-1):
                    A = false;
                    break;

                case 0: // Exibindo todas as informacoes;

                    System.out.println("Exibindo  Informações\n");

                    System.out.println("Engenheira: " + peppy.getNome() + ", Associada a " + (peppy.getPiloto()).getNome());

                    System.out.println("Piloto: " + (estrela.getPiloto().getNome() + ", Vitórias: " + estrela.getPiloto().getVitorias()));
                    System.out.println("Numero: " + estrela.getNumero());
                    System.out.println("Equipe: " + (estrela.getEquipe().getNome()) + ", fundada em " + (estrela.getEquipe()).getAnoFund());

                    System.out.println("\nPatrocinadores: \n");

                    for(Patrocinador p : patroChroma)
                    {
                        System.out.println("\tNome: " + p.getNome() + ",\t Valor: " + p.getValor());
                    }

                    System.out.println("Ligado: " + estrela.getLigado());
                    System.out.println("Velocidade: " + estrela.getVel());
                    System.out.println("Velocidade Maxima: " + estrela.getVelMax());

                    System.out.println("\n");

                    break;

                case 1: // Ligando o carro;

                    estrela.OnOf();

                    System.out.println("Ligado: " + estrela.getLigado());

                    break;

                case 2: // Acelerando;

                    estrela.acelerar();

                    break;

                case 3: // Freando;

                    estrela.frear();

                    break;

                case 4: // Parando;

                    estrela.parar();

                    break;

                default: // Caso digite outro valor;

                    System.out.println("Comano Inválido \n");

            }




        }while(A);
    }
}
