package enumeracao.dominio;
/*
    Enum – é um tipo especial de classe no Java que representa um conjunto fixo de constantes, ou seja, valores predefinidos que não podem ser alterados. É utilizado quando temos uma quantidade limitada de opções e queremos garantir que uma variável ou atributo aceite somente os valores definidos naquele enum.
*/ 
public enum TipoCliente {
    PESSOA_FISICA(1, "Pessoa Física"),
    PESSOA_JURIDICA(2, "Pessoa Jurídica");

    public int valor;
    private String nomeRelatorio;

    TipoCliente(int valor, String nomeRelatorio) {
       this.valor = valor;
       this.nomeRelatorio = nomeRelatorio;
    }

    public static TipoCliente tipoClientePorNomeRelatorio(String nomeRelatorio) {
        for (TipoCliente tipoCliente : values()) {
            if(tipoCliente.getNomeRelatorio().equals(nomeRelatorio)) {
                return tipoCliente;
            }
        }    
        return null;
    }

    public String getNomeRelatorio() {
        return nomeRelatorio;
    }

    public int getValor() { return valor; }
}
