package modificadorestatico.dominio;
/*
    bloco de inicialização - bloco de inicializacao que pode está em qualquer lugar na minha classe que vai sempre executar todas as vezes
    que eu criar uma instancia desse meu objeto, é executado antes do meu construtor
*/
public class Anime {
    private String nome;
    private static int[] episodios;
    // Quando o objeto é criado:
    // 0 - Bloco de inicialização estático é executado quando a JVM carregar a classe
    // 1 - Alocado espaço em memória pro objeto
    // 2- Cada atributo de classe é criado e inicializado com valores default ou o que for passado;
    // 3 - Bloco de inicialização é executado
    // 4 - Construtor é executado
    static {
        System.out.println("Dentro do bloco de inicialização estático 1");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i+1;
        }
    } // executa 1 vez apenas

    static {
        System.out.println("Dentro do bloco de inicialização estático 2");
    }

    static {
        System.out.println("Dentro do bloco de inicialização estático 3");
    }

    {
        System.out.println("Dentro do bloco de inicialização não estático");
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime() {
        for (int episodio : Anime.episodios) {
            System.out.print(episodio + " ");
        }
        System.out.println();
    }

    public String getNome() {
        return this.nome;
    }

    public int[] getEpisodios() {
        return this.episodios;
    }
}
