package introducaometodos.dominio;

public class Estudante {
    public String nome;
    public int idade;
    public char sexo;

    public void imprime() {
        System.out.println("--------------------------");
        System.out.println(this.nome); // this: refere-se a algo dentro da classe
        System.out.println(this.idade);
        System.out.println(this.sexo);
    }
}
