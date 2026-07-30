package service;

import model.Funcionario;
import model.RegistroPonto;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroService {
    private List<RegistroPonto> registros = new ArrayList<>();

    public String registrar(Funcionario funcionario, LocalDate data, LocalTime entrada, LocalTime saida) {
        if (!funcionario.batePonto()) {
            return "ERRO: " + funcionario.getClass().getSimpleName() + " nao bate ponto!";
        }
        if (entrada.isBefore(LocalTime.of(6, 0))) {
            return "ERRO: Horario de entrada nao pode ser antes das 06:00!";
        }
        if (saida.isAfter(LocalTime.of(22, 0))) {
            return "ERRO: Horario de saida nao pode ser apos as 22:00!";
        }
        if (!saida.isAfter(entrada)) {
            return "ERRO: Horario de saida deve ser posterior ao horario de entrada!";
        }

        long minutosTrabalhados = Duration.between(entrada, saida).toMinutes() - 60;
        double horasTrabalhadas = Math.max(0, minutosTrabalhados / 60.0);
        double horasExtras = Math.max(0, horasTrabalhadas - 8);

        if (horasExtras > funcionario.limiteHoraExtra()) {
            return "ERRO: Limite de horas extras excedido! "
                    + funcionario.getClass().getSimpleName()
                    + " pode fazer no maximo " + funcionario.limiteHoraExtra() + "h extras por dia.";
        }

        registros.add(new RegistroPonto(funcionario, data, entrada, saida));
        return "Registro realizado com sucesso!";
    }

    public List<RegistroPonto> listarPorFuncionario(int idFuncionario) {
        List<RegistroPonto> resultado = new ArrayList<>();
        for (RegistroPonto r : registros) {
            if (r.getFuncionario().getId() == idFuncionario) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}
