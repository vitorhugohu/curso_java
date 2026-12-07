package interfaces.dominio;
/*
    Interface(implements) - é um tipo de estrutura que define um conjunto de métodos que uma classe é obrigada a implementar (sobrescrever).
    Ela funciona como um contrato, determinando quais comportamentos uma classe deve possuir, mas sem definir necessariamente como eles serão executados.
    
    Contrato. é permitido fazer a implmentação de multiplas interfaces
 */
public interface DataLoader {
    // por padrao todos os atributos são constantes na interface
    public static final int MAX_DATA_SIZE = 10;
    void load(); // por padrao todos os metodos de uma interface sao public e abstract

    // default - métodos opcionais(metodos concretos), logo as classes filhas nao precisa implementar esses metodos
    default void checkPermission() {
        System.out.println("Fazendo checagem de permissões");
    }

    public static void retrieveMaxDataSize() {
        System.out.println("Dentro do retrieveMaxDataSize na interface");
    }
}
