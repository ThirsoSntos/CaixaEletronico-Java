package CaixaEletronico;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CaixaEletronico caixa = new CaixaEletronico();

        System.out.println("============================================");
        System.out.println("     BEM-VINDO AO CAIXA ELETRONICO         ");
        System.out.println("============================================");

        boolean rodando = true;

        while (rodando) {

            System.out.println("\n============================================");
            System.out.println("             MENU PRINCIPAL                 ");
            System.out.println("============================================");
            System.out.println("  MODULO DO CLIENTE:");
            System.out.println("    1 - Efetuar Saque");
            System.out.println("  MODULO DO ADMINISTRADOR:");
            System.out.println("    2 - Relatorio de Cedulas");
            System.out.println("    3 - Valor Total Disponivel");
            System.out.println("    4 - Reposicao de Cedulas");
            System.out.println("    5 - Definir Cota Minima");
            System.out.println("  OUTROS:");
            System.out.println("    0 - Sair");
            System.out.println("============================================");
            System.out.print("Digite sua opcao: ");

            int opcao = lerInteiro(scanner);

            switch (opcao) {

                case 1:
                    System.out.println("\n--- EFETUAR SAQUE ---");
                    System.out.print("Digite o valor do saque: R$ ");
                    int valorSaque = lerInteiro(scanner);
                    System.out.println("\n" + caixa.sacar(valorSaque));
                    break;

                case 2:
                    System.out.println("\n--- RELATORIO DE CEDULAS ---");
                    System.out.println(caixa.pegaRelatorioCedulas());
                    break;

                case 3:
                    System.out.println("\n--- VALOR TOTAL DISPONIVEL ---");
                    System.out.println(caixa.pegaValorTotalDisponivel());
                    break;

                case 4:
                    System.out.println("\n--- REPOSICAO DE CEDULAS ---");
                    System.out.println("Cedulas aceitas: 2, 5, 10, 20, 50, 100, 200" );
                    System.out.print("Digite o valor da cedula: R$ ");
                    int valorCedula = lerInteiro(scanner);
                    System.out.print("Digite a quantidade: ");
                    int quantidade = lerInteiro(scanner);
                    System.out.println(caixa.reposicaoCedulas(valorCedula, quantidade));
                    break;

                case 5:
                    System.out.println("\n--- DEFINIR COTA MINIMA ---");
                    System.out.print("Digite o valor minimo do caixa: R$ ");
                    int cotaMinima = lerInteiro(scanner);
                    System.out.println(caixa.armazenaCotaMinima(cotaMinima));
                    break;

                case 0:
                    System.out.println("\nObrigado por usar nosso caixa eletronico!");
                    System.out.println("Ate logo!");
                    rodando = false;
                    break;

                default:
                    System.out.println("Opcao invalida! Digite um numero entre 0 e 5.");
                    break;
            }
        }

        scanner.close();
    }

    private static int lerInteiro(Scanner scanner) {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Entrada invalida! Digite apenas numeros.");
            return -1;
        }
    }
}