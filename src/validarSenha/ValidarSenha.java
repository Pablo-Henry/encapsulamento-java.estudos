package validarSenha;

public class ValidarSenha {
    private String user;
    private String password;
    private static int tentativas = 3;
    private static boolean tf = true;

    public ValidarSenha(String user, String password) {
        this.user = user;
        this.password = password;
    }


    public void validarSenha(String usuario, String senha){
        if ( usuario.equalsIgnoreCase(this.user) && senha.equalsIgnoreCase(this.password) ){
            System.out.println("Login bem-sucedido!");
            System.out.println("Bem vindo - " + this.getUser());
            ValidarSenha.tf = false;
        } else {
            tentativas -= 1;
            System.out.println("Senha incorreta. Tentativas restantes: " + tentativas);
            ValidarSenha.tf = false;
        }

    }

    public String getUser() {
        return user;
    }

    public static boolean getTf() {
        return tf;
    }
}
