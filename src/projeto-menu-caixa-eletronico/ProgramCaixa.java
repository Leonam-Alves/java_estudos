import java.util.Scanner;

public class ProgramCaixa {
    public static double depositar(double saldo, double deposito){
        if (deposito > 0){
            saldo += deposito;
        } else {
            System.out.println("Não foi possível realizar o depósito");
        }
        return saldo;
    }

    public static double sacar(double saldo, double saque){
        if (saque <= saldo && saque > 0){
            saldo -= saque;
        }
        else {
            System.out.println("Não foi possível realizar o saque");
        }
        return saldo;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double saldo = 1000.0;
        int opcao;

        while (true){
            System.out.println("-------------------------------");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.println("-------------------------------");

            opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("-------------------------------");
                    System.out.println("Seu saldo atual é: R$ " + saldo);
                    break;
                case 2:
                    System.out.println("-------------------------------");
                    System.out.println("Quanto você deseja depositar?");
                    double deposito = sc.nextDouble();
                    saldo = depositar(saldo, deposito);
                    break;
                case 3:
                    System.out.println("-------------------------------");
                    System.out.println("Quanto você deseja sacar?");
                    double saque = sc.nextDouble();
                    saldo = sacar(saldo, saque);
                    break;
                case 4:
                    System.out.println("-------------------------------");
                    System.out.println("Saindo do sistema...");
                    return;
                default:
                    System.out.println("-------------------------------");
                    System.out.println("Opção inválida!");
            }
        }
    }
}
