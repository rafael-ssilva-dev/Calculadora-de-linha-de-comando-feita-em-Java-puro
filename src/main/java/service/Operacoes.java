package service;

public class Operacoes {


    public double soma(double primeiroNumero, double segundoNumero){
        return primeiroNumero + segundoNumero;
    }

    public double subtracao(double primeiroNumero, double segundoNumero){
        return primeiroNumero - segundoNumero;
    }

    public double divisao(double primeiroNumero, double segundoNumero){

        if (segundoNumero == 0){
            throw new ArithmeticException("Não é possível dividir por 0 ");
        }
            return primeiroNumero / segundoNumero;

    }

    public double multiplicacao(double primeiroNumero, double segundoNumero){
        return primeiroNumero * segundoNumero;
    }




}
