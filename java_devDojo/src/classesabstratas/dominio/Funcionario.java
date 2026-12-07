package classesabstratas.dominio;
/*
    A classe vai se passar a ser um template quando for abstrata, a funcao dela é ser extentida ou seja herdada para outras classes. Pode ter metodos concretos e abstratos
    Método abstrato é o método sem corpo, eles so podem exister em classes abstratas. Se tiver um metodo abstrado, ele vai precisar ser implementado em todas as classes que herdam da Classe Abstrata desse metodo.
    Se tiver uma classe abstrata extendendo de outra classe abstrata, ela não é obrigada a implementar os metodos, mas as classes filhas da classe que herda a classe abstrata precisará ter, ou caso eu implemente os metodos na class abstrata que as classes filhas herdam dela, eu nao terei que implementar os metodos nas classes filhas
*/
public abstract class Funcionario extends Pessoa{
    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        calculaBonus();
    }

    public abstract void calculaBonus();

    

    @Override
    public void imprime() {
        System.out.println("Imprimindo...");
    }

    @Override
    public String toString() {
        return "Funcionario [nome=" + nome + ", salario=" + salario + "]";
    }
}
