public class Veiculo {

    private String modelo;
    private String placa;
    private double valorDiaria;
    private boolean disponivel;

    // Construtor: todo veículo começa disponível
    public Veiculo(String modelo, String placa, double valorDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    // Getters
    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    // Único setter permitido: valorDiaria (deve ser > 0)
    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            System.out.println("Erro: o valor da diária deve ser maior que zero. Valor anterior mantido: " + this.valorDiaria);
        } else {
            this.valorDiaria = valorDiaria;
        }
    }

    // Alugar somente se estiver disponível
    public void alugar() {
        if (!disponivel) {
            System.out.println("Erro: o veículo já está alugado.");
        } else {
            disponivel = false;
            System.out.println("Veículo alugado com sucesso.");
        }
    }

    // Devolver somente se estiver alugado
    public void devolver() {
        if (disponivel) {
            System.out.println("Erro: o veículo já está disponível (não está alugado).");
        } else {
            disponivel = true;
            System.out.println("Veículo devolvido com sucesso.");
        }
    }

    // Calcular locação: diária × dias. Se dias <= 0, mensagem e retorna 0
    public double calcularLocacao(int dias) {
        if (dias <= 0) {
            System.out.println("Erro: a quantidade de dias deve ser maior que zero.");
            return 0;
        }
        return valorDiaria * dias;
    }

    // Exibir informações
    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Valor da diária: R$ " + valorDiaria);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}