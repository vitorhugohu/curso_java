package introducaometodos.dominio;

/*
    Acoplamento é o quanto uma classe conhece da outra. O quão uma classe está conectada com uma outra classe

    modificador de acesso public - permitir o usuário acessar os atributos de uma classe
    modificador de acesso private - não permiti o usuário acessar os atributos de uma classe

    set - atribuir valores aos meus atributos, quando tiver o modificador de acesso privado
    get - pega valores dos meus atributos privados
*/

public class Pessoa {
    private String nome;
    private int idade;

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
    }

    // atribuir valores ao meus atributos privados
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if(idade < 0) {
            System.out.println("Idade inválida");
            return;
        }
        this.idade = idade;
    }

     // pega valores dos meus atributos privados
    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }
}
