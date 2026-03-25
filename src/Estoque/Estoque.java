package Estoque;

public class Estoque {

    private String nome;
    private double preco;

    public Estoque(String nome, double preco) {
        this.nome = nome;

        if ( this.preco > 0 ){
            this.preco = preco;
        } else {
            System.out.println("Preço inválido.");
            System.out.println("Produto: " + getNome());
            System.out.println("Preço: " + getPreco() + "\n");
        }
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
