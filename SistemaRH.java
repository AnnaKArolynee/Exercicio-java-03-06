import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaRH {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Para ler a data no formato brasileiro

        int opcao = 0;

        do {
            System.out.println("\n--- MENU SISTEMA RH ---");
            System.out.println("1. Adicionar gerente");
            System.out.println("2. Adicionar atendente");
            System.out.println("3. Listar todos os funcionários");
            System.out.println("4. Mostrar salário de funcionário (Por CPF)");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer do teclado

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Gerente: ");
                    String nomeG = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpfG = scanner.nextLine();
                    System.out.print("Salário Base: ");
                    double salarioG = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Data de Nascimento (dd/mm/aaaa): ");
                    LocalDate dataG = LocalDate.parse(scanner.nextLine(), formatter);

                    listaFuncionarios.add(new Gerente(nomeG, cpfG, salarioG, dataG));
                    System.out.println("Gerente adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Nome do Atendente: ");
                    String nomeA = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpfA = scanner.nextLine();
                    System.out.print("Salário Base: ");
                    double salarioA = scanner.nextDouble();
                    System.out.print("Valor da Comissão: ");
                    double comissaoA = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Data de Nascimento (dd/mm/aaaa): ");
                    LocalDate dataA = LocalDate.parse(scanner.nextLine(), formatter);

                    listaFuncionarios.add(new Atendente(nomeA, cpfA, salarioA, dataA, comissaoA));
                    System.out.println("Atendente adicionado com sucesso!");
                    break;

                case 3:
                    if (listaFuncionarios.isEmpty()) {
                        System.out.println("Nenhum funcionário cadastrado.");
                    } else {
                        System.out.println("\n--- Lista de Funcionários ---");
                        for (Funcionario f : listaFuncionarios) {
                            System.out.println(f);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Informe o CPF do funcionário: ");
                    String cpfBusca = scanner.nextLine();
                    boolean encontrado = false;

                    for (Funcionario f : listaFuncionarios) {
                        if (f.getCpf().equals(cpfBusca)) {
                            // Aqui o polimorfismo acontece em tempo de execução:
                            // Se 'f' for Gerente, traz com o bônus. Se for Atendente, traz o salário normal.
                            System.out.println("Funcionário: " + f.getNome());
                            System.out.println("Salário Calculado: R$" + f.getSalario());
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Funcionário com o CPF informado não foi encontrado.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}