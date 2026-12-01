package construtores.dominio;
/*
    Sobrecarga de métodos - um método com o mesmo nome de outro, porem o tipo ou a quantidade dos parâmetros são diferentes

    construtores - inicializador dos objetos e ele força seguir algumas regras. Sempre é inicializado primeiro do que os outros métodos

    sobrecarga de construtores - construtores com o mesmo nome, porem o tipo ou a quantidade dos parâmetros são diferentes

    this() - chama um construtor dentro de um construtor, precisando ser a primeira linha executada no código do construtor
*/
public class Anime {
    private String nome;
    private String tipo;
    private int episodios;
    private String genero;
    private String estudio;

    public Anime(String nome, String tipo, int episodios, String genero) {
        this(); // construtor chama outro consturo, Anime()
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
        this.genero = genero;
    }

     public Anime(String nome, String tipo, int episodios, String genero, String estudio) {
        this(nome, tipo, episodios, genero); // construtor chama o construtor acima dele
        this.estudio = estudio;
    }

    public Anime() {
        System.out.println("Dentro do construtor sem argumentos");
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getGenero() {
        return this.genero;
    }

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.tipo);
        System.out.println(this.episodios);
        System.out.println(this.genero);
        System.out.println(this.estudio);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    public int getEpisodios() {
        return this.episodios;
    }
}
