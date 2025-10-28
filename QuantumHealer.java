package org.example;

import java.util.Random;

public class QuantumHealer extends QuantumEntity implements Meditatable, Healable {

    private static final Random RANDOM = new Random();

    public QuantumHealer(String name) {
        super(name, RANDOM.nextDouble() * 15);
    }

    public QuantumHealer(String name, double vibration) {
        super(name, vibration);
    }

    @Override
    public void heal(QuantumEntity target) {
        double healAmount = RANDOM.nextDouble() * 3;
        target.setVibration(target.getVibration() + healAmount);
        System.out.println(name + " heals " + target.getName() +
                " by +" + String.format("%.2f", healAmount) + " Hz");
    }

    @Override
    public void update() {
        double drift = RANDOM.nextDouble() - 0.5;
        vibration = Math.max(0, vibration + drift);
        System.out.println(name + " balances energy, vibration " + String.format("%.2f", vibration));
    }

    @Override
    public void describe() {
        System.out.printf("%s radiates healing energy at %.2f Hz%n", name, vibration);
    }


    public void meditate() {
        double calm = RANDOM.nextDouble();
        vibration += calm;
        System.out.println(name + " enters deep meditation, vibration +" + String.format("%.2f", calm));
    }
}

