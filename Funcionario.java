import java.time.LocalDate;

public class Funcionario {
    private String nome;
    private String cpf;
    private double salario;
    private LocalDate dataNascimento; // Usando a API moderna de data do Java

    public Funcionario(String nome, String cpf, double salario, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
        this.dataNascimento = dataNascimento;
    }

    // Método que será polimórfico
    public double getSalario() {
        return this.salario;
    }

    // Getters e Setters para permitir o acesso aos atributos
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public void setSalario(double salario) { this.salario = salario; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Salário Base: R$" + salario;
    }
}