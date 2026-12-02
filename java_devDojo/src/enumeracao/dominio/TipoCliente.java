package enumeracao.dominio;
/*
    Enum – é um tipo especial de classe no Java que representa um conjunto fixo de constantes, ou seja, valores predefinidos que não podem ser alterados. É utilizado quando temos uma quantidade limitada de opções e queremos garantir que uma variável ou atributo aceite somente os valores definidos naquele enum.
*/ 
public enum TipoCliente {
    PESSOA_FISICA(1),
    PESSOA_JURIDICA(2);

    public final int VALOR;

    TipoCliente(int valor) {
       this.VALOR = valor;
    }

}
