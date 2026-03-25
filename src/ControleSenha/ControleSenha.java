package ControleSenha;

public class ControleSenha {
    private String senha;

    public ControleSenha(String senha) {
        this.senha = senha;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senhaAtual, String novaSenha ) {

        if ( senhaAtual.equalsIgnoreCase( this.getSenha() ) ) {
            this.senha = novaSenha;
            System.out.println("Senha atualizada com sucesso!");
        } else{
            System.out.println("Senha incorreta!");
        }

    }
}
