package introducao;

public class Aula07Arrays03 {
    public static void main(String[] args) {
        int[] numeros = new int[3];
        int[] numeros2 = { 1, 2, 3, 4, 5 };
        int[] numeros3 = new int[] { 1, 6, 9, 3, 5 };

        for (int i = 0; i < numeros3.length; i++) {
            System.out.println(numeros3[i]);
        }

        // não da o indice no foreach,ele é uma forma simples do for normal para pegar
        // apenas os
        // valores do array
        for (int num : numeros2) {
            System.out.println(num);
        }
    }
}
