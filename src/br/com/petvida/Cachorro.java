package br.com.petvida;

public class Cachorro extends Animal {
    private String raca;
    private Porte porte;

    public Cachorro(String nome, int idade, double peso, Tutor tutor, String raca, Porte porte) {
        super(nome, idade, peso, tutor);
        setRaca(raca);
        setPorte(porte);
    }

    @Override
    public String emitirSom() {
        return "Au au!";
    }

    @Override
    public double calcularValorConsulta() {
        return super.calcularValorConsulta() + porte.getAdicional();
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        if (raca == null || raca.isBlank()) {
            this.raca = "SRD";
        } else {
            this.raca = raca;
        }
    }

    public Porte getPorte() {
        return porte;
    }

    public void setPorte(Porte porte) {
        if (porte == null) {
            throw new IllegalArgumentException("Porte é obrigatório.");
        }
        this.porte = porte;
    }
}
