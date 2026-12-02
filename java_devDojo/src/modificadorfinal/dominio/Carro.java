package modificadorfinal.dominio;
/*
    final -> representa uma constante, logo o valor da variável nunca irá murdar

    Quando é colocado final na classe, nenhuma classe poderá herdar dela ou seja não é possivel fazer herança da classe com final

    Quando tem um final em um método, ele nunca poderá ser sobrescrito
*/
public class Carro {
    private String nome;
    public static final double VELOCIDADE_LIMITE = 250;
    public final Comprador COMPRADOR = new Comprador();

    public final void imprime() {
        System.out.println(this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
}
