package br.com.petvida;

public abstract class Animal {
    public static final double VALOR_BASE_CONSULTA = 100.0;

    private String nome;
    private int idade;
    private double peso;
    private Tutor tutor;

    public Animal(String nome, int idade, double peso, Tutor tutor) {
        setNome(nome);
        setIdade(idade);
        setPeso(peso);
        setTutor(tutor);
        tutor.adicionarAnimal(this);
    }

    public abstract String emitirSom();

    public double calcularValorConsulta() {
        return VALOR_BASE_CONSULTA;
    }

    public void exibirFicha() {
        String especie = getClass().getSimpleName();
        System.out.println(nome + " (" + especie + ") | " + idade + " anos | " + peso + " kg"
                + " | Tutor: " + tutor.getNome() + " | Som: " + emitirSom());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa.");
        }
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso deve ser maior que zero.");
        }
        this.peso = peso;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        if (tutor == null) {
            throw new IllegalArgumentException("Tutor é obrigatório.");
        }
        this.tutor = tutor;
    }
}
