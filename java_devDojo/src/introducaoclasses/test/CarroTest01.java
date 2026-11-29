package introducaoclasses.test;

import introducaoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro renegade = new Carro();
        renegade.nome = "Renegade";
        renegade.modelo = "4x4";
        renegade.ano = 2022;

        Carro logan = new Carro();
        logan.nome = "Logan";
        logan.modelo = "1.0";
        logan.ano = 2012;

        renegade = logan; // renegade vai apontar para o mesmo espaço de memória do logan

        System.out.println("Nome: " + renegade.nome + ", Modelo: " + renegade.modelo + ", Ano: " + renegade.ano);
        System.out.println("Nome: " + logan.nome + ", Modelo: " + logan.modelo + ", Ano: " + logan.ano);
    }
}
