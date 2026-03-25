package Estoque;

public class MainEstoque {
    static void main(String[] args) {
        Estoque prod1 = new Estoque("Mouse", -51.60);

        System.out.println(prod1.getNome());
        System.out.println(prod1.getPreco());

    }
}
