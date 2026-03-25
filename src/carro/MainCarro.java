package carro;

public class MainCarro {
    public static void main(String[] args) {
        Carro civic = new Carro("Civic LXS", "ABC-1234", 2020);

        System.out.println("Carro cadastrado: ");
        System.out.println("Modelo: " + civic.getModelo());
        System.out.println("Placa: " + civic.getPlaca());
        System.out.println("Ano: " + civic.getAno());
    }
}
