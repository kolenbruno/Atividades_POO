public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Carlos", "2026001", 18, 8.5);

        System.out.println("=== Estado inicial ===");
        aluno.exibirDados();

        System.out.println("\n=== Operação: alterar nome para Pedro ===");
        aluno.setNome("Pedro");

        System.out.println("\n=== Operação: alterar idade para 20 ===");
        aluno.setIdade(20);

        System.out.println("\n=== Operação: alterar idade para -5 ===");
        aluno.setIdade(-5);

        System.out.println("\n=== Operação: alterar nota para 9 ===");
        aluno.setNota(9);

        System.out.println("\n=== Operação: alterar nota para 15 ===");
        aluno.setNota(15);

        System.out.println("\n=== Operação: alterar nome para vazio ===");
        aluno.setNome("");

        System.out.println("\n=== Resultado final ===");
        aluno.exibirDados();
    }
}