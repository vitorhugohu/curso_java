package polimorfismo.test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import polimorfismo.repositorio.Repositorio;
import polimorfismo.servico.RepositorioArquivo;
import polimorfismo.servico.RepositorioMemoria;

public class RepositorioTeste {
    public static void main(String[] args) {
        Repositorio repositorio = new RepositorioMemoria();
        repositorio.salvar();
        List<String> list = new ArrayList<>();
        list.add("Goku");
        list.add("Vegeta");
        list.add("Kuririn");
        System.out.println(list);
    }
}
