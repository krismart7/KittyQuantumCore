package org.example;

import java.util.Random;

public class QuantumKitty extends QuantumEntity
implements Ascendable, Meditatable, Interactable {
    private static final Random RANDOM = new Random();

    public QuantumKitty(String name) {
        super(name, RANDOM.nextDouble() * 10);
    }

    public QuantumKitty(String name, double vibration) {
        super(name, vibration);
    }

    @Override
    public void ascend() {
        if (vibration >= 20) {
            System.out.println(name + " ascends to a higher dimension!");
        } else {
            System.out.println(name + " is not ready to ascend.");
        }
    }

    @Override
    public void meditate() {
        double boost = RANDOM.nextDouble() * 2;
        vibration += boost;
        System.out.println(name + " meditates, vibration +" + String.format("%.2f", boost));
    }

    @Override
    public void interact(QuantumEntity other) {
        double temp = this.vibration;
        this.vibration = other.getVibration();
        other.setVibration(temp);
        System.out.println(this.name + " swaps vibration with " + other.getName());
    }


    @Override
    public void update() {
        double delta = RANDOM.nextDouble();
        vibration += delta;
        System.out.println(name + " updates, vibration +" + String.format("%.2f", delta));
    }

    @Override
    public void describe() {
        System.out.printf("%s vibrates at %.2f Hz%n", name, vibration);
    }

    public void purr() {
        System.out.println(name + "purrs in quantum harmony");
    }

}
