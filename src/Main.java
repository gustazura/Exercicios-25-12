import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        /*ex1 - Crie um programa que solicite ao usuário digitar um número.
        Se o número for positivo, exiba "Número positivo", caso contrário, exiba "Número negativo".*/
        Scanner scanner = new Scanner(System.in);
        int num = 0;

        System.out.println("Digite um número inteiro");
        num = scanner.nextInt();

        if (num > 0) {
            System.out.println("Seu número é positivo!");
        } else {
            System.out.println("Seu número é negativo!");
        }



        /*ex2 - Peça ao usuário para inserir dois números inteiros. Compare os números e imprima
         uma mensagem indicando se são iguais, diferentes, o primeiro é maior ou o segundo é maior.*/
        Scanner scanner1 = new Scanner(System.in);
        int n1 = 0;
        int n2 = 0;

        System.out.println("Insira o primeiro número inteiro: ");
        n1 = scanner1.nextInt();
        System.out.println("Insira o segundo número inteiro: ");
        n2 = scanner1.nextInt();

        if (n1 == n2) {
            System.out.println("Os números são iguais!");
        } else if (n1 != n2 && n1 > n2) {
            System.out.println(n1 +" é maior que "+ n2);
        } else {
            System.out.println(n2 +" é maior que "+ n1);
        }


        /*ex3 - Crie um menu que oferece duas opções ao usuário: "1. Calcular área do quadrado" e
        "2. Calcular área do círculo". Solicite a escolha do usuário e realize o cálculo da área
        com base na opção selecionada.*/
        Scanner scanner3 = new Scanner(System.in);
        int opcoes;
        double lado = 0;
        double a1;
        double raio = 0;
        double a2;

        System.out.println("Bem-vindo a calculadora de áreas! Digite 1 para calcular a área do quadrado e 2 para a área do cículo");
        opcoes = scanner.nextInt();

            if (opcoes == 1) {
                System.out.println("Qual o tamanho do lado do quadrado em cm: ");
                lado = scanner3.nextDouble();
                a1 = lado * lado;
                System.out.println("A área do quadrado é " + a1 + "cm^2");

            } else if (opcoes == 2) {
                System.out.println("Indique o tamanho do raio do círculo (diâmetro/2) em cm: ");
                raio = scanner3.nextDouble();
                a2 = 3.14 * (raio * raio);
                System.out.println("A área do círculo é " + a2 + " cm^2");
            } else {
                System.out.println("Opção inválida! Selecione a opção 1 ou 2");
            }





        /*ex4 - Crie um programa que solicite ao usuário um número e exiba a tabuada desse número de 1 a 10.*/
        Scanner scanner4 = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner4.nextInt();

        System.out.println("Tabuada do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }




        /*ex5 - Crie um programa que solicite ao usuário a entrada de um número inteiro. Verifique se o número
        é par ou ímpar e exiba uma mensagem correspondente.*/
        Scanner scanner5 = new Scanner(System.in);
        int numParOuImpar = 0;

        System.out.println("Digite um número inteiro: ");
        numParOuImpar = scanner.nextInt();

        if (numParOuImpar % 2 == 0) {
            System.out.println("Seu número é par");
        } else {
            System.out.println("Seu número é ímpar");
        }




        /*ex6 - Crie um programa que solicite ao usuário um número e calcule o fatorial desse número.*/

        Scanner scanner6 = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numFatorial = scanner6.nextInt();

        int fatorial = 1;

        for (int i = 1; i <= numFatorial; i++) {
            fatorial *= i;
        }

        System.out.println("O fatorial de " + numFatorial + " é: " + fatorial);
        }
    }
}