import java.util.Scanner;

public class Main {
    public static boolean autenticar(String usuarioDigitado, String senhaDigitada){
        final String USUARIO_CORRETO = "admin";
        final String SENHA_CORRETA = "admin123";

        return USUARIO_CORRETO.equals(usuarioDigitado) && SENHA_CORRETA.equals(senhaDigitada);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int tentativas = 3;

        while (tentativas > 0){
            System.out.println("---------------- Login ----------------");

            System.out.println("Usuário: ");
            String tentativaUsuario = sc.nextLine();

            System.out.println("Senha: ");
            String tentativaSenha = sc.nextLine();

            if (autenticar(tentativaUsuario, tentativaSenha)){
                System.out.println("Login efetuado com sucesso!");
                return;
            }

            else {
                System.out.println("Usuário ou senha incorreto(s)!");
                tentativas = tentativas - 1;
                System.out.printf("Restam apenas %d tentativas.%n", tentativas);
            }
        }

        System.out.println("Acesso bloqueado, não restam mais tentativas.");

        }
    }

