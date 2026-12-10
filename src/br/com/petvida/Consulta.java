package br.com.petvida;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Consulta {
    private Animal animal;
    private LocalDate data;
    private String motivo;
    private double valor;

    public Consulta(Animal animal, LocalDate data, String motivo) {
        if (animal == null) {
            throw new IllegalArgumentException("Animal é obrigatório.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Motivo é obrigatório.");
        }
        this.animal = animal;
        this.data = data;
        this.motivo = motivo;
        this.valor = animal.calcularValorConsulta();
    }

    public Consulta(Animal animal, String motivo) {
        this(animal, LocalDate.now(), motivo);
    }

    public void exibirResumo() {
        String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(dataFormatada + " | " + animal.getNome() + " (" + animal.getTutor().getNome() + ")"
                + " | " + motivo + " | R$ " + String.format("%.2f", valor));
    }

    public Animal getAnimal() {
        return animal;
    }

    public LocalDate getData() {
        return data;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getValor() {
        return valor;
    }
}
