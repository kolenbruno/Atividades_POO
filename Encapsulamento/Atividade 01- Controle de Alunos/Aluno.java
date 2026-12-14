public class Aluno {

    private String nome;
    private String matricula;
    private int idade;
    private double nota;

    // Construtor
    public Aluno(String nome, String matricula, int idade, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        this.idade = idade;
        this.nota = nota;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdade() {
        return idade;
    }

    public double getNota() {
        return nota;
    }

    // Setter para nome (não pode ser vazio ou nulo)
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome não pode ser vazio ou nulo. Valor anterior mantido: " + this.nome);
        } else {
            this.nome = nome;
        }
    }

    // Setter para idade (deve ser maior que zero)
    public void setIdade(int idade) {
        if (idade <= 0) {
            System.out.println("Erro: a idade deve ser maior que zero. Valor anterior mantido: " + this.idade);
        } else {
            this.idade = idade;
        }
    }

    // Setter para nota (deve estar entre 0 e 10, inclusive)
    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Erro: a nota deve estar entre 0 e 10. Valor anterior mantido: " + this.nota);
        } else {
            this.nota = nota;
        }
    }

    
    // Método para exibir todos os dados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Idade: " + idade);
        System.out.println("Nota: " + nota);
    }
}