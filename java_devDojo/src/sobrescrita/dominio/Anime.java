package sobrescrita.dominio;

public class Anime {
    private String nome;

    @Override // serve para ter certeza de que esteja sobrescrevendo um método
    public String toString() {
        return "Anime: " + this.nome;
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
