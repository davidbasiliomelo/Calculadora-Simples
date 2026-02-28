import java.util.Scanner;

public class main {
    public static void clear() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

class Calculadora {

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

    // Implementar

    public static double potencia(int a, int b) {
        return (double) Math.pow( a, b);
    }

    public static double raiz(int a) {// Avisar caso a raiz não exista
        if (a < 0){
            System.out.println("Não é possível calcular raiz de números negativos.");
            return 0;
        }

        double resultado = Math.sqrt(a);

        if (resultado == (int) resultado) {
            System.out.println("A raiz quadrada de "+a+" é "+(int)resultado+" (exata)");
        } else {
            System.out.println("A raiz quadrada de "+a+" é aproximadamente "+resultado+" (não exata)");
        }
        return resultado;
    }

    public static long fat(int a) {
        if (a < 0) {
            throw new IllegalArgumentException("Fatorial não existe para número negativo.");
        }

        long resultado = 1;

        for (int i = 1; i <= a; i++) {
            resultado *= i;
        }

        return resultado;
    }
    public static int porcentagem(int a, int b) {
        return (a / 100) * b;
    }

    public static int media(int a, int b) {
        return (a + b) / 2;
    }

}

class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int escolha = 0;

        do {
            System.out.println(" ");
            System.out.println("--------- Calculadora Simples ---------");
            System.out.println("| somar        [1]   Potencia     [6] |");
            System.out.println("| Multiplicar  [2]   Raiz         [7] |");
            System.out.println("| Dividir      [3]   Fatorial     [8] |");
            System.out.println("| Potencia     [4]   Porcentagem  [9] |");
            System.out.println("| Media        [5]   sair        [10] |");
            System.out.println("---------------------------------------");
            System.out.print("Qual você deseja: ");
            escolha = sc.nextInt();

            main.clear();

            int n1, n2, resultado;
            double resultados;

            switch (escolha) {
                case 1:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultado = Calculadora.somar(n1, n2);
                    System.out.println("A Soma do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                    break;
                case 2:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultado = Calculadora.multi(n1, n2);
                    System.out.println("A Multiplicação do " + n1 + " Com o " + n2 + " é Igual á " + resultado);
                    break;
                case 3:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultado = Calculadora.div(n1, n2);
                    System.out.println("A Divisão do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                    break;
                case 4:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultado = Calculadora.sub(n1, n2);
                    System.out.println("A Subtração do " + n1 + " Mais o " + n2 + " é Igual á " + resultado);
                    break;
                case 5:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultados = Calculadora.media(n1, n2);
                    System.out.println("A média de " + n1 + " e " + n2 + " é Igual á " + resultados);
                    break;
                case 6:
                    System.out.print("Digite o Número1: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite o Número2: ");
                    n2 = sc.nextInt();
                    resultados = Calculadora.potencia( n1, n2);
                    System.out.println("A Potência de "+n1+" ao "+n2+" é "+resultados);
                    break;
                case 7:
                    System.out.print("Digite o Numero: ");
                    n1 = sc.nextInt();
                    resultados = Calculadora.raiz(n1);
                    System.out.println("A Raiz de "+n1+" é: "+ resultados);
                    break;
                case 8:
                    System.out.print("Digite um Numero: ");
                    n1 = sc.nextInt();
                    long resultad = Calculadora.fat(n1);
                    System.out.println("Fatorial de "+n1+" é "+resultad);
                    break;
                case 9:
                    System.out.print("Digite o Número: ");
                    n1 = sc.nextInt();
                    System.out.print("Digite a Porcentagem: ");
                    n2 = sc.nextInt();
                    resultado = Calculadora.porcentagem(n1,n2);
                    System.out.println(n2+"% de "+n1+" é "+resultado);
                    break;
                case 10:
                    System.out.println("Saindo do Sistema...");
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
            System.out.println("Você deseja Continuar? ");
            System.out.println("[1] Sim [2] Não");
            int questao = sc.nextInt();
            if (questao == 2) {
                escolha = +10;
                System.out.println("Saindo Do Programa...");
            } else {
                main.clear();
            }

        } while (escolha != 10);
        sc.close();
    }
}