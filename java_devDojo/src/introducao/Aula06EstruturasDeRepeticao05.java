package introducao;

/*
    Break - encerra completamente a estrutura de repetição, mesmo que ainda existam iterações para executar.
    Continue - não encerra o laço. Ele apenas interrompe a iteração atual e passa para a próxima.
*/
public class Aula06EstruturasDeRepeticao05 {
    // Dado o valor de um carro, descubra em quantas vezes ele pode ser parcelado
    // Condição valorParcela >= 1000
    public static void main(String[] args) {
        int valorTotal = 30_000;
        for (int parcela = (int) valorTotal; parcela >= 1; parcela--) {
            double valorParcela = valorTotal / parcela;
            if (valorParcela < 1000) {
                continue;
            }
            System.out.println("Parcela " + parcela + " R$ " + valorParcela);
        }
    }
}
