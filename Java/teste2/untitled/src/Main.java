
import java.util.Scanner;

class Scratch {
    public static int somar(int a, int b) {
        return a + b;
    }

    public static int multi(int a, int b) {
        return a * b;
    }

    public static int div(int a, int b) {
        return a / b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-------Calculadora Simples-------");
        System.out.println("somar       [1]");
        System.out.println("multiplicar [2]");
        System.out.println("Dividir     [3]");
        System.out.println("Subtrair    [4]");
        System.out.println("Sair        [5]");
        System.out.print("Você deseja: ");
        int escolha = sc.nextInt();
        int n1, n2, resultado;

        switch (escolha) {
            case 1:
                System.out.print("Digite o Número1: ");
                n1 = sc.nextInt();
                System.out.print("Digite o Número2: ");
                n2 = sc.nextInt();
                resultado = somar(n1,n2);
                System.out.println("A Soma do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                break;
            case 2:
                System.out.print("Digite o Número1: ");
                n1 = sc.nextInt();
                System.out.print("Digite o Número2: ");
                n2 = sc.nextInt();
                resultado = multi(n1,n2);
                System.out.println("A Multiplicação do " + n1 + " Com o " + n2 + " é Igual á " + resultado);
                break;
            case 3:
                System.out.print("Digite o Número1: ");
                n1 = sc.nextInt();
                System.out.print("Digite o Número2: ");
                n2 = sc.nextInt();
                resultado = div(n1,n2);
                System.out.println("A Divisão do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                break;
            case 4:
                System.out.print("Digite o Número1: ");
                n1 = sc.nextInt();
                System.out.print("Digite o Número2: ");
                n2 = sc.nextInt();
                resultado = sub(n1,n2);
                System.out.println("A Subtração do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                break;
            case 5:
                System.out.println("Calculadora Fechando...");
                break;
            default:
                System.out.println("Opção Inválida");
        }
    }
}