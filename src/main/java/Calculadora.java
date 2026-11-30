import service.Operacoes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    Operacoes operacoes = new Operacoes();



    public void calcular(){


        Scanner leitor = new Scanner(System.in);

        while (true){

            System.out.println("""
                    /////////////////////////////////////////////////////////
                                    BEM-VINDO A CALCULADORA
                    /////////////////////////////////////////////////////////
                    
                    Digite a operação desejada:
                    
                    1 - Soma
                    2 - Subtração
                    3 - Divisão
                    4 - Multiplicação
                    0 - Encerrar
                    """);

            int operacao;
            double primeiroNumero;
            double segundoNumero;

            try {
                operacao = leitor.nextInt();

                if (operacao == 0){
                    System.out.println("Obrigado por usar nossos serviços");
                    break;
                }

                System.out.println("Digite o primeiro numero:");
                primeiroNumero = leitor.nextDouble();

                System.out.println("Digite o segundo numero");
                segundoNumero = leitor.nextDouble();

            }catch (InputMismatchException e){
                System.out.println("ERRO! entrada inválida");
                leitor.nextLine();
                continue;
            }

            double resultado;

            switch (operacao){
                case 1:
                    resultado = operacoes.soma(primeiroNumero,segundoNumero);
                    System.out.println("O resultado da soma entre %.2f e %.2f é igual a %.2f".formatted(primeiroNumero,segundoNumero,resultado));
                    break;

                case 2:
                    resultado = operacoes.subtracao(primeiroNumero,segundoNumero);
                    System.out.println("O resultado da subtração entre %.2f e %.2f é igual a %.2f".formatted(primeiroNumero,segundoNumero,resultado));
                    break;

                case 3:
                    try {
                        resultado = operacoes.divisao(primeiroNumero,segundoNumero);
                        System.out.println("O resultado da divisão entre %.2f e %.2f é igual a %.2f".formatted(primeiroNumero,segundoNumero,resultado));
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    resultado = operacoes.multiplicacao(primeiroNumero,segundoNumero);
                    System.out.println("O resultado da multiplicação entre %.2f e %.2f é igual a %.2f".formatted(primeiroNumero,segundoNumero,resultado));
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");

            }


        }

        leitor.close();



    }




}
