package introducaometodos.test;

import introducaometodos.dominio.Calculadora;

public class CalculadoraTest02 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        double resultado = calculadora.divideDoisNumeros(20, 2);
        System.out.println(resultado);
        System.out.println(calculadora.divideDoisNumeros(20, 0));
        System.out.println(calculadora.divideDoisNumeros02(20, 0));
        System.out.println("--------------");
        calculadora.imprimeDivisaoDeDoisNumeros(86, 5);
    }
}
