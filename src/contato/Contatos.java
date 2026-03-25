package contato;

import java.util.ArrayList;
import java.util.List;

public class Contatos {
    private String nome;
    private String telefone;
    private static List<Contatos> listaContatos = new ArrayList<>();

    public Contatos(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public static List<Contatos> exibeLista(){
        return listaContatos;
    }

    public static void addContato (Contatos contato){
        listaContatos.add(contato);
    }

}
