public class Main {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo("Fiat Uno", "ABC1D23", 120.0);

        System.out.println("=== Estado inicial ===");
        veiculo.exibirInformacoes();

        System.out.println("\n=== Alugar ===");
        veiculo.alugar();

        System.out.println("\n=== Tentar alugar novamente ===");
        veiculo.alugar();

        System.out.println("\n=== Calcular locação de 5 dias ===");
        System.out.println("Valor da locação: R$ " + veiculo.calcularLocacao(5));

        System.out.println("\n=== Devolver ===");
        veiculo.devolver();

        System.out.println("\n=== Tentar devolver novamente ===");
        veiculo.devolver();

        System.out.println("\n=== Alterar diária para -50 ===");
        veiculo.setValorDiaria(-50);

        System.out.println("\n=== Alterar diária para 150 ===");
        veiculo.setValorDiaria(150);

        System.out.println("\n=== Estado final ===");
        veiculo.exibirInformacoes();
    }
}