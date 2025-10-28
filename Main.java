package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Matrix matrix = Matrix.getInstance();

        QuantumKitty nyx = new QuantumKitty("Nyx");
        QuantumKitty luna = new QuantumKitty("Luna", 12.5);
        QuantumHealer aura = new QuantumHealer("Aura");

        matrix.addEntity(nyx);
        matrix.addEntity(luna);
        matrix.addEntity(aura);

        System.out.println("Quantum Matrix Simulation");
        matrix.describeAll();

        matrix.updateAll();
        matrix.meditateAll();
        matrix.healAll();
        matrix.ascendAll();
        matrix.describeAll();
    }
}