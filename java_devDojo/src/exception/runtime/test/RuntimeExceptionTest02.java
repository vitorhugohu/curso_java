package exception.runtime.test;

public class RuntimeExceptionTest02 {
    public static void main(String[] args) {
        System.out.println(divisao(1, 0));
    }

    // avisando as pessoas que vao usar meu motodo que é possivel que seja lancada
    // uma exceção
    private static int divisao(int a, int b) throws IllegalArgumentException {
        if (b == 0) {
            // lançando exceção
            throw new IllegalArgumentException("Argumento inválido");
        }
        return 0;
    }
}
