public class Funcionario {

    private String nome;
    private String cargo;
    private double salario;
    private String matricula;

    // Construtor
    public Funcionario(String nome, String cargo, double salario, String matricula) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.matricula = matricula;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public String getMatricula() {
        return matricula;
    }

    // Setter nome (impede vazio/nulo)
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome não pode ser vazio ou nulo. Valor anterior mantido: " + this.nome);
        } else {
            this.nome = nome;
        }
    }

    // Setter cargo (impede vazio/nulo)
    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) {
            System.out.println("Erro: o cargo não pode ser vazio ou nulo. Valor anterior mantido: " + this.cargo);
        } else {
            this.cargo = cargo;
        }
    }

    // NÃO existem setters para matrícula nem salário

    // Método específico: aumenta salário somente se percentual > 0
    public void aumentarSalario(double percentual) {
        if (percentual <= 0) {
            System.out.println("Erro: o percentual de aumento deve ser maior que zero. Salário mantido: " + this.salario);
        } else {
            this.salario = this.salario + (this.salario * percentual / 100.0);
            System.out.println("Salário atualizado para: R$ " + this.salario);
        }
    }

    // Método específico: salário anual simplificado
    public double calcularSalarioAnual() {
        return this.salario * 12;
    }

    // Exibir informações
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário anual: R$ " + calcularSalarioAnual());
    }
}