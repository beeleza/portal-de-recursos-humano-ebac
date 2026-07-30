import model.*;
import service.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FuncionarioService funcionarioService = new FuncionarioService();
        RegistroService registroService = new RegistroService();
        int nextId = 1;

        System.out.println("=== PORTAL DE RECURSOS HUMANOS ===");
        System.out.println("Bem-vindo ao sistema de registro de ponto!");
        System.out.println();

        while (true) {
            System.out.println("=== MENU ===");
            System.out.println("1 - Criar funcionario");
            System.out.println("2 - Listar funcionarios");
            System.out.println("3 - Buscar funcionario por ID");
            System.out.println("4 - Remover funcionario");
            System.out.println("5 - Registrar ponto");
            System.out.println("6 - Listar registros de um funcionario");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcao invalida!");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Tipos: 1-Gerente, 2-Coordenador, 3-Analista, 4-Assistente, 5-Estagiario");
                    System.out.print("Tipo: ");
                    int tipo = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    Funcionario func;
                    switch (tipo) {
                        case 1 -> func = new Gerente(nextId, nome);
                        case 2 -> func = new Coordenador(nextId, nome);
                        case 3 -> func = new Analista(nextId, nome);
                        case 4 -> func = new Assistente(nextId, nome);
                        case 5 -> func = new Estagiario(nextId, nome);
                        default -> {
                            System.out.println("Tipo invalido!");
                            continue;
                        }
                    }
                    funcionarioService.adicionar(func);
                    System.out.println("Funcionario criado! ID: " + nextId);
                    nextId++;
                    break;

                case 2:
                    funcionarioService.listar();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idBusca = Integer.parseInt(scanner.nextLine());
                    Funcionario f = funcionarioService.buscarPorId(idBusca);
                    if (f == null) {
                        System.out.println("Funcionario nao encontrado!");
                    } else {
                        System.out.println(f);
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    int idRemover = Integer.parseInt(scanner.nextLine());
                    funcionarioService.remover(idRemover);
                    System.out.println("Funcionario removido (se existia).");
                    break;

                case 5:
                    System.out.print("ID do funcionario: ");
                    int idReg = Integer.parseInt(scanner.nextLine());
                    Funcionario fReg = funcionarioService.buscarPorId(idReg);
                    if (fReg == null) {
                        System.out.println("Funcionario nao encontrado!");
                        break;
                    }
                    System.out.print("Data (dd/MM/yyyy): ");
                    String dataStr = scanner.nextLine();
                    System.out.print("Entrada (HH:mm): ");
                    String entradaStr = scanner.nextLine();
                    System.out.print("Saida (HH:mm): ");
                    String saidaStr = scanner.nextLine();

                    try {
                        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        LocalDate data = LocalDate.parse(dataStr, dtf);
                        DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime entrada = LocalTime.parse(entradaStr, tf);
                        LocalTime saida = LocalTime.parse(saidaStr, tf);

                        String resultado = registroService.registrar(fReg, data, entrada, saida);
                        System.out.println(resultado);
                    } catch (DateTimeParseException e) {
                        System.out.println("ERRO: Formato de data/hora invalido!");
                    }
                    break;

                case 6:
                    System.out.print("ID do funcionario: ");
                    int idListReg = Integer.parseInt(scanner.nextLine());
                    List<RegistroPonto> regs = registroService.listarPorFuncionario(idListReg);
                    if (regs.isEmpty()) {
                        System.out.println("Nenhum registro encontrado para este funcionario.");
                    } else {
                        System.out.println("Registros do funcionario ID " + idListReg + ":");
                        for (RegistroPonto r : regs) {
                            System.out.println("  " + r);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opcao invalida!");
            }
            System.out.println();
        }
    }
}
