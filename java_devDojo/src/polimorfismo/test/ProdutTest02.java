package polimorfismo.test;

import polimorfismo.dominio.Computador;
import polimorfismo.dominio.Produto;
import polimorfismo.dominio.Tomate;

/*
    Polimorfismo - é um dos pilares da POO que permite que objetos de diferentes classes utilizem métodos com o mesmo nome, mas apresentem comportamentos diferentes, dependendo do objeto que está executando o método.
*/

public class ProdutTest02 {
    public static void main(String[] args) {
        // Polimorfismo
        Produto produto = new Computador("Ryzen 9", 3000);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());
        System.out.println("-----------------");

        Produto produto2 = new Tomate("Americano", 20);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());

    }
}
