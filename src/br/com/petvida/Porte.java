package br.com.petvida;

public enum Porte {
    PEQUENO(0.0),
    MEDIO(20.0),
    GRANDE(40.0);

    private final double adicional;

    Porte(double adicional) {
        this.adicional = adicional;
    }

    public double getAdicional() {
        return adicional;
    }
}
