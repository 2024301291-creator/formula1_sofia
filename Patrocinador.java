package avaliacao.formula1.sofia;

public class Patrocinador {

        private String nome;
        private double valor;

        public Patrocinador(String nome, double valor)
        {
                this.nome = nome;
                this.valor = valor;
        }


        // SET

        public void setNome(String nome)
        {this.nome = nome;}

        public void setValor(double valor)
        {this.valor = valor;}

        // GET

        public String getNome()
        {return nome;}

        public double getValor()
        {return valor;}
}
