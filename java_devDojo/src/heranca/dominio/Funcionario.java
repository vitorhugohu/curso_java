package heranca.dominio;
/*
    Herança(é um) - é um conceito da POO que permite que uma classe (subclasse) herde atributos e métodos de outra classe (superclasse), possibilitando o reaproveitamento de código e estabelecendo uma relação entre elas.

    superclasse - É a classe que fornece atributos e métodos para outra classe por meio da herança. Também é conhecida como classe pai.

    subclasse - é a classe em que você está trabalhando, quando ela herda de outra classe.

    Superclasse = classe pai.
    Subclasse = classe filha.
*/
public class Funcionario extends Pessoa {
    private double salario;

    static {
        System.out.println("Dentro do bloco de inicialização estático de Funcionario");
    }

    {
        System.out.println("Dentro do bloco de inicialização não estático de Funcionario 1");
    }

    {
        System.out.println("Dentro do bloco de inicialização não estático de Funcionario 2");
    }

    public Funcionario(String nome) {
        super(nome); // chama o construtor da classe pai que só passa o nome
        System.out.println("Dentro do construtor de funcionário"); 
    }

    // É quando uma subclasse redefine um método herdado da superclasse, mantendo sua assinatura (nome, parâmetros e tipo de retorno compatível), mas fornecendo uma implementação própria.
    public void imprime() {
        super.imprime(); //  super é uma palavra-chave utilizada para acessar membros da superclasse, como construtores, atributos e métodos.
        System.out.println(this.salario);
    }

    public void relatorioPagamento() {
        System.out.println("Eu " + this.nome + " recebi o salário de " + this.salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
