package introducaometodos.test;

import introducaometodos.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("João");
        funcionario.setIdade( 29);
        funcionario.setSalarios(new double[]{1200, 987.32, 2000});
        
        funcionario.imprime();
    }
}
