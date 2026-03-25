package avalicaoFilme;

public class MainFilme {
    public static void main(String[] args) {
        Filme filme = new Filme("miranha");

        filme.avalia(5);
        filme.avalia(4);
        filme.avalia(2);
        filme.avalia(3);
        filme.avalia(5);

        System.out.println("Media de avaliações: " + filme.mediaAvaliacao());

    }
}
