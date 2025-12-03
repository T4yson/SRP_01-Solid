package SRP;

public class AplicacaoSRP {
    public static void main(String[] args) {

        Funcionarios funcionario = new Funcionarios("Maria Silva", 6000.00, "Gerente");

        CalculadoraSalario calculadora = new CalculadoraSalario();
        double salarioLiquido = calculadora.calcularSalarioLiquido(funcionario);

        FuncionarioRepository repositorio = new FuncionarioRepository();
        repositorio.salvarNoBancoDeDados(funcionario);

        System.out.println();

        RelatorioFuncionario relatorio = new RelatorioFuncionario();
        relatorio.imprimirRelatorio(funcionario, salarioLiquido);
    }
}