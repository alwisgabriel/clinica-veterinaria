package br.com.petvida;

import java.util.ArrayList;
import java.util.List;

public class Clinica {
    private String nome;
    private List<Tutor> tutores;
    private List<Consulta> consultas;

    public Clinica(String nome) {
        this.nome = nome;
        this.tutores = new ArrayList<>();
        this.consultas = new ArrayList<>();
    }

    public void cadastrarTutor(Tutor t) {
        for (Tutor tutor : tutores) {
            if (tutor.getCpf().equals(t.getCpf())) {
                throw new IllegalArgumentException("Já existe tutor com este CPF.");
            }
        }
        tutores.add(t);
    }

    public void registrarConsulta(Consulta c) {
        if (!tutores.contains(c.getAnimal().getTutor())) {
            throw new IllegalArgumentException("Tutor não cadastrado na clínica.");
        }
        consultas.add(c);
    }

    public void listarConsultas() {
        System.out.println("=== Consultas - " + nome + " ===");
        for (Consulta c : consultas) {
            c.exibirResumo();
        }
    }

    public double calcularFaturamento() {
        double total = 0;
        for (Consulta c : consultas) {
            total += c.getValor();
        }
        return total;
    }

    public String getNome() {
        return nome;
    }

    public List<Tutor> getTutores() {
        return tutores;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }
}
