package introducaometodos.test;

import introducaometodos.dominio.Calculadora;

public class CalculadoraTest03 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        int num1 = 1;
        int num2 = 2;
       calculadora.alteraDoisNumeros(num1, num2); // passa uma cópia do num1 e num2 para o metodo alteraDoisNumeros, logo o valor de num1 e num2 não muda.
    }
}
