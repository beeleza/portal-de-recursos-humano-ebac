package service;

import model.Funcionario;

import java.util.ArrayList;
import java.util.List;

public class FuncionarioService {
    private List<Funcionario> funcionarios = new ArrayList<>();

    public void adicionar(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public Funcionario buscarPorId(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) {
                return f;
            }
        }

        return null;
    }

    public void remover(int id) {
        funcionarios.removeIf(f -> f.getId()==id);
    }

    public void listar() {
        funcionarios.forEach(System.out::println);
    }
}
