package br.com.petvida;

import java.util.ArrayList;
import java.util.List;

public class Tutor {
    private String nome;
    private final String cpf;
    private String telefone;
    private List<Animal> animais;

    public Tutor(String nome, String cpf, String telefone) {
        setNome(nome);
        if (cpf == null || cpf.length() != 11) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos.");
        }
        this.cpf = cpf;
        this.telefone = telefone;
        this.animais = new ArrayList<>();
    }

    public void adicionarAnimal(Animal a) {
        if (a == null) {
            throw new IllegalArgumentException("Animal é obrigatório.");
        }
        if (animais.contains(a)) {
            throw new IllegalArgumentException("Animal já adicionado a este tutor.");
        }
        animais.add(a);
    }
    public void listarAnimais() {
        System.out.println("=== Animais de " + nome + " ===");
        for (Animal a : animais) {
            a.exibirFicha();
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Animal> getAnimais() {
        return animais;
    }
    @Override
    public String toString() {
        return "Tutor: " + nome + " (CPF " + cpf + ")";
    }
}
