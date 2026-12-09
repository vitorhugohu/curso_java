package exception.runtime.test;

public class RuntimeExceptionTest03 {
    public static void main(String[] args) {
        abreConecao();
    }

    private static String abreConecao() {
        try {
            System.out.println("Abrindo arquivo");
            System.out.println("Escrevendo dados no arquivo");
            return "conexão aberta";
        } catch (Exception e) {
            e.printStackTrace(); // mostra a exceção
        } finally { // sempre é executado
            System.out.println("Fechando recurso liberado pelo SO");
        }
        return null;
    }
}
