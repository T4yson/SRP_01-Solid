package SRP;

class FuncionarioRepository {

    public void salvarNoBancoDeDados(Funcionarios funcionario) {
        // Simula a lógica de conexão e escrita em qualquer repositório de dados
        System.out.println("--- Persistência ---");
        System.out.println("Funcionario " + funcionario.getNome() + " salvo no banco de dados.");
        // A implementação real do acesso a dados iria aqui.
    }
}