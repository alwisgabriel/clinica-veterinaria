package br.com.petvida;

public class Gato extends Animal {
    private boolean castrado;

    public Gato(String nome, int idade, double peso, Tutor tutor, boolean castrado) {
        super(nome, idade, peso, tutor);
        this.castrado = castrado;
    }

    @Override
    public String emitirSom() {
        return "Miau!";
    }

    @Override
    public double calcularValorConsulta() {
        if (castrado) {
            return super.calcularValorConsulta();
        }
        return super.calcularValorConsulta() + 15.0;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }
}
