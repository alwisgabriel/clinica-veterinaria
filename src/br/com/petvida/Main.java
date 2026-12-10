package br.com.petvida;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. clínica
        Clinica clinica = new Clinica("PetVida");

        // 2. tutores
        Tutor ana = new Tutor("Ana Souza", "12345678901", "(48) 99999-1111");
        Tutor bruno = new Tutor("Bruno Lima", "98765432100", "(48) 99999-2222");
        clinica.cadastrarTutor(ana);
        clinica.cadastrarTutor(bruno);



        Cachorro rex = new Cachorro("Rex", 5, 32.5, ana, "Labrador", Porte.GRANDE);
        Gato mia = new Gato("Mia", 3, 4.2, bruno, false);
        Cachorro bob = new Cachorro("Bob", 2, 8.0, bruno, "Poodle", Porte.PEQUENO);

        // 4. animais de cada tutor
        ana.listarAnimais();
        bruno.listarAnimais();

        // 5. polimorfismo (passei raiva)
        List<Animal> animais = new ArrayList<>();
        animais.add(rex);
        animais.add(mia);
        animais.add(bob);
        System.out.println("=== Sons (polimorfismo) ===");
        for (Animal a : animais) {
            System.out.println(a.getNome() + ": " + a.emitirSom());
        }

        // 6. consulta
        clinica.registrarConsulta(new Consulta(rex, "Vacinação"));
        clinica.registrarConsulta(new Consulta(mia, "Check-up"));
        clinica.registrarConsulta(new Consulta(bob, "Vermifugação"));

        // 7. lista o faturamento
        clinica.listarConsultas();
        System.out.println("Faturamento total: R$ " + String.format("%.2f", clinica.calcularFaturamento()));

        // 8. valida
        try {
            rex.setPeso(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao alterar peso: " + e.getMessage());
        }
    }
}
