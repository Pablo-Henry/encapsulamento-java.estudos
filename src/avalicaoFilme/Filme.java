package avalicaoFilme;

import java.util.ArrayList;
import java.util.List;

public class Filme {
    private String nomeFilme;
    private List<Integer> avaliacaoFilme = new ArrayList<>();

    public Filme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }


    public void avalia(int avaliacao) {
        if ( avaliacao < 0 || avaliacao > 5 ) {
            System.out.println("Avaliação invalida! Avalie entre 1 e 5");
        }

        avaliacaoFilme.add(avaliacao);

    }


    public double mediaAvaliacao () {
        int soma = 0;
        for ( int avaliacao : this.avaliacaoFilme ){
            soma += avaliacao;
        }
        return (double) soma / this.avaliacaoFilme.size();
    }

}
