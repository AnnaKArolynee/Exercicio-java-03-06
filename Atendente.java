import java.time.LocalDate;

public class Atendente extends Funcionario {
    private double comissao;

    public Atendente(String nome, String cpf, double salario, LocalDate dataNascimento, double comissao) {
        super(nome, cpf, salario, dataNascimento);
        this.comissao = comissao;
    }

    public double getComissao() { return comissao; }
    public void setComissao(double comissao) { this.comissao = comissao; }

    @Override
    public String toString() {
        return super.toString() + " (Atendente - Comissão: R$" + comissao + ")";
    }
}
