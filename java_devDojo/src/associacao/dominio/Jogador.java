package associacao.dominio;
/*
    Associação é o relacionamento entre dois objetos

    Associação unidirecional - Uma classe conhece a outra, mas a segunda não conhece a primeira.
    Associação bidirecional - As duas classes conhecem uma à outra, ou seja, ambas possuem referências.
*/
public class Jogador {
    private String nome;
    private Time time;

    public void imprime() {
        System.out.println(this.nome);
        if(time != null) {
            System.out.println(time.getNome());
        }
    }

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    } 
}
