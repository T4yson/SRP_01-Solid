package SRP;

class CalculadoraSalario {

    public double calcularSalarioLiquido(Funcionarios funcionario) {
        double salarioBase = funcionario.getSalarioBase();

        // Lógica de negócio: 10% de imposto se > R$5000, senão 5%.
        if (salarioBase > 5000.00) {
            System.out.println("Cálculo: Aplicando 10% de imposto.");
            return salarioBase * 0.90;
        } else {
            System.out.println("Cálculo: Aplicando 5% de imposto.");
            return salarioBase * 0.95;
        }
    }
}