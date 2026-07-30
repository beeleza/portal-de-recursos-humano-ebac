package model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RegistroPonto {
    private Funcionario funcionario;
    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;

    public RegistroPonto(Funcionario funcionario, LocalDate data, LocalTime entrada, LocalTime saida) {
        this.funcionario = funcionario;
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getEntrada() {
        return entrada;
    }

    public LocalTime getSaida() {
        return saida;
    }

    public double horasTrabalhadas() {
        long minutos = Duration.between(entrada, saida).toMinutes();
        minutos -= 60;
        return Math.max(0, minutos / 60.0);
    }

    public double horasExtras() {
        return Math.max(0, horasTrabalhadas() - 8);
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return funcionario.getClass().getSimpleName() + " " + funcionario.getNome()
                + " | Data: " + data.format(dtf)
                + " | " + entrada + " - " + saida
                + " | " + String.format("%.1f", horasTrabalhadas()) + "h trab."
                + " | " + String.format("%.1f", horasExtras()) + "h extras";
    }
}
