package introducao;

/*
    Arrays Multidimensionais - são arrays que possuem outros
    arrays dentro deles, permitindo armazenar dados em diferentes
    dimensões, como linhas e colunas (matrizes). Cada elemento é
    acessado por meio de índices.
*/
public class Aula08ArraysMultidimensionais01 {
    public static void main(String[] args) {
        int[][] dias = new int[3][3];
        dias[0][0] = 31;
        dias[0][1] = 28;
        dias[0][2] = 31;

        dias[1][0] = 31;
        dias[1][1] = 28;
        dias[1][2] = 31;

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                System.out.println(dias[i][j]);
            }
        }

        System.out.println("-------------------------------");
        /*
         * Primeiro for: percorre cada array dentro de dias
         * Segundo for: percorre cada número inteiro dentro de arrBase
         */
        for (int[] arrBase : dias) {
            for (int num : arrBase) {
                System.out.println(num);
            }
        }

    }
}
