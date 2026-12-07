package enumeracao.dominio;

public enum TipoPagamento {
    DEBITO {
        // sobrescrita do metodo calcularDesconto quando for debito
        @Override 
        public double calcularDesconto(double valor) {
            return valor * 0.1;
        }
    }, CREDITO {
         // sobrescrita do metodo calcularDesconto quando for credito
        @Override 
        public double calcularDesconto(double valor) {
            return valor * 0.05;
        }
    };

    public abstract double calcularDesconto(double valor); // abstrato - método que nao tem corpo, logo ele foi criado apenas para ser sobrescrito
}