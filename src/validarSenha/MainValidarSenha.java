package validarSenha;

import java.util.Scanner;

public class MainValidarSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String usuario, senha;
        ValidarSenha user = new ValidarSenha("Pablo Henry", "itlindoturma6");
        while (true) {
            System.out.println("Digite seu usuário: ");
            usuario = scanner.nextLine();

            System.out.println("Digite sua Senha: ");
            senha = scanner.nextLine();

            user.validarSenha(usuario, senha);

            if (!ValidarSenha.getTf()){
                break;
            }
        }

    }
}
