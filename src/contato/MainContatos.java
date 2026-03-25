package contato;

public class MainContatos {
    static void main(String[] args) {

        Contatos contato1 = new Contatos("João Silva", "(11) 99999-0000");
        Contatos contato2 = new Contatos("Luana Santos", "(21) 98888-0000");

        Contatos.addContato(contato1);
        Contatos.addContato(contato2);

        int i = 1;
        for(Contatos contato : Contatos.exibeLista() ){

            System.out.println(i + "." + contato.getNome() + " - " + contato.getTelefone());
            i++;

        }





    }

}
