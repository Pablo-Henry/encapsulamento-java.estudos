package ControleSenha;

public class MainSenha {
    public static void main(String[] args) {
        ControleSenha senha1 = new ControleSenha("123");

        System.out.println("Pré alteração: " + senha1.getSenha());
        senha1.setSenha("123", "1234");
        System.out.println("Pós alteração: " + senha1.getSenha());


    }
}
