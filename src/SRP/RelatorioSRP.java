package SRP;

class RelatorioFuncionario {

    public void imprimirRelatorio(Funcionarios funcionario, double salarioLiquido) {
        System.out.println("--- Relatório de Funcionário ---");
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println("Salário Base: R$ " + String.format("%.2f", funcionario.getSalarioBase()));
        System.out.println("Salário Líquido: R$ " + String.format("%.2f", salarioLiquido));
        System.out.println("--------------------------------");
    }
}