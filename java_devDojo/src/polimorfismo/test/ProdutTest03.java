package polimorfismo.test;

import polimorfismo.dominio.Computador;
import polimorfismo.dominio.Produto;
import polimorfismo.dominio.Tomate;
import polimorfismo.servico.CalculadoraImposto;

/*
    Polimorfismo - é um dos pilares da POO que permite que objetos de diferentes classes utilizem métodos com o mesmo nome, mas apresentem comportamentos diferentes, dependendo do objeto que está executando o método.
*/

public class ProdutTest03 {
    public static void main(String[] args) {
        // Polimorfismo
        Produto produto = new Computador("Ryzen 9", 3000);
  
        Tomate tomate = new Tomate("Americano", 20);
        tomate.setDataValidade("11/12/2021");

        CalculadoraImposto.calcularImposto(tomate);
        System.out.println("------------------");
        CalculadoraImposto.calcularImposto(produto);
    }
}
