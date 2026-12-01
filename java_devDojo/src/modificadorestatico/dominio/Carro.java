package modificadorestatico.dominio;
/*
    
    Modificador static: faz com que um atributo ou método pertença à classe, e não a uma instância (objeto) específica.

    Quando um atributo é static, todas as instâncias daquela classe compartilham o mesmo dado. Portanto, qualquer alteração feita nesse atributo será refletida para todos os objetos que acessam esse mesmo atributo. Não pode acessar variáveis de instancias dentro de métodos estáticos.
*/
public class Carro {
    private String nome;
    private double velocidadeMaxima;
    private static double velocidadeLimite = 250;

    public Carro(String nome, double velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public void imprime() {
        System.out.println("-------------");
        System.out.println("Nome: " + this.nome);
        System.out.println("Velocidade máxima: " + this.velocidadeMaxima);
        System.out.println("Velocidade limite: " + this.velocidadeLimite);
    }

    public static void setVelocidadeLimite(double velocidadeLimite) {
        Carro.velocidadeLimite = velocidadeLimite;
    }

    public static double getVelocidadeLimite() {
        return velocidadeLimite;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setVelocidadeMaxima(double velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public double getVelocidadeMaxima() {
        return this.velocidadeMaxima;
    }
}
