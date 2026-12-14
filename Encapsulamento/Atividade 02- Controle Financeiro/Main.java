public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Mariana", "Desenvolvedora", 3000.0, "F001");

        System.out.println("=== Estado inicial ===");
        funcionario.exibirInformacoes();

        System.out.println("\n=== Aumentar salário em 10% ===");
        funcionario.aumentarSalario(10);

        System.out.println("\n=== Aumentar salário em -20% ===");
        funcionario.aumentarSalario(-20);

        System.out.println("\n=== Alterar cargo para Analista ===");
        funcionario.setCargo("Analista");

        System.out.println("\n=== Alterar cargo para vazio ===");
        funcionario.setCargo("");

        System.out.println("\n=== Calcular salário anual ===");
        System.out.println("Salário anual: R$ " + funcionario.calcularSalarioAnual());

        System.out.println("\n=== Dados atualizados ===");
        funcionario.exibirInformacoes();
    }
}