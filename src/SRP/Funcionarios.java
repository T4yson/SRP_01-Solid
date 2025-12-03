package SRP;

// RESPONSABILIDADE ÚNICA: Entidade de Dados (Gerir Dados do Funcionário)
class Funcionarios {
    private String nome;
    private double salarioBase;
    private String cargo;

    public Funcionarios(String nome, double salarioBase, String cargo) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.cargo = cargo;
    }

    // Getters
    public String getNome() { return nome; }
    public double getSalarioBase() { return salarioBase; }
    public String getCargo() { return cargo; }

    // Setters (Omitidos para simplificar)
}