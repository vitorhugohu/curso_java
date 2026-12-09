package exception.runtime.test;

//    RunTimeException - São exceções que acontecem durante a execução do programa.

public class RunTimeExceptionTest01 {
    public static void main(String[] args) {
        /*
         * Checked (São exceções que o compilador exige que você trate com try/catch ou
         * declare com throws)
         * Unchecked (São exceções que o compilador não exige que você trate com
         * try/catch ou declare com throws))
         */
        Object object = null;
        System.out.println(object.toString());
    }
}
