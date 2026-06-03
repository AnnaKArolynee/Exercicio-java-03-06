import java.time.LocalDate;

public class Gerente extends Funcionario {

    public Gerente(String nome, String cpf, double salario, LocalDate dataNascimento) {
        super(nome, cpf, salario, dataNascimento); // Chama o construtor da superclasse
    }

    // Polimorfismo: Modifica o comportamento do método original
    @Override
    public double getSalario() {
        return super.getSalario() + 2000.00;
    }

    @Override
    public String toString() {
        return super.toString() + " (Gerente - Salário com Bonificação: R$" + getSalario() + ")";
    }
}
