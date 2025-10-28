package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Matrix {
    private static Matrix instance;
    private final List<QuantumEntity> entities = new ArrayList<>();

    private Matrix() {
    }

    public static Matrix getInstance() {
        if (instance == null) {
            instance = new Matrix();
        }
        return instance;
    }

    public void addEntity(QuantumEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null.");
        }
        entities.add(entity);
    }

    public List<QuantumEntity> getEntities() {
        return List.copyOf(entities);
    }

    public void updateAll() {
        entities.forEach(QuantumEntity::update);
    }

    public void meditateAll() {
        entities.stream()
                .filter(e -> e instanceof Meditatable)
                .map(e -> (Meditatable) e)
                .forEach(Meditatable::meditate);
    }

    public void healAll() {
        entities.stream()
                .filter(e -> e instanceof Healable)
                .map(e -> (Healable) e)
                .forEach(healer ->
                        entities.forEach(target -> {
                            if (healer != target) {
                                healer.heal(target);
                            }
                        })
                );
    }

    public void ascendAll() {
        entities.stream()
                .filter(e -> e instanceof Ascendable)
                .map(e -> (Ascendable) e)
                .forEach(Ascendable::ascend);
    }

    public void describeAll() {
        entities.forEach(QuantumEntity::describe);
    }

    public void analyze() {
        // Lista namn på alla katter med vibration > 10
        List<String> highVibrationNames = entities.stream()
                .filter(e -> e.getVibration() > 10)
                .map(QuantumEntity::getName)
                .toList();
        System.out.println("High vibration entities: " + highVibrationNames);

        // Högsta vibration
        entities.stream()
                .max(Comparator.comparingDouble(QuantumEntity::getVibration))
                .ifPresent(e -> System.out.println("Highest vibration: " + e.getName() + " (" + e.getVibration() + "Hz)"));

        // Beräkna genomsnittlig vibration
        double average = entities.stream()
                .mapToDouble(QuantumEntity::getVibration)
                .average()
                .orElse(0.0);
        System.out.println("Average vibration: " + String.format("%.2f", average) + " Hz");

        //Gruppera efter typ
        var grouped = entities.stream()
                .collect(Collectors.groupingBy(e -> e.getClass().getSimpleName()));
        grouped.forEach((type, list) ->
                System.out.println(type + ": " + list.size() + " entities"));

        // Filtrera QuantumKitty med vibration < 5
        var calmKitties = entities.stream()
                .filter(e -> e instanceof QuantumKitty)
                .filter(e -> e.getVibration() > 5)
                .map(QuantumEntity::getName)
                .toList();
        System.out.println("Calm kities (<5 Hz): " + calmKitties);

        // Räkna QuantumHealer med vibration > 8
        long strongHealers = entities.stream()
                .filter(e -> e instanceof QuantumHealer)
                .filter(e -> e.getVibration() > 8)
                .count();
        System.out.println("Strong healers (>8 HZ): " + strongHealers);


        // Lista namn + vibration som strängar
        var nameVibrations = entities.stream()
                .map(e -> e.getName() + ": " + String.format("%.2f", e.getVibration()) + " Hz")
                .toList();
        System.out.println("All vibrations: " + nameVibrations);

        // Summera total vibration
        double totalVibration = entities.stream()
                .mapToDouble(QuantumEntity::getVibration)
                .sum();
        System.out.println("Total vibration: " + String.format("%.2f", totalVibration) + " Hz");


        // Mappa vibrationer till aura-states
        var auraMap = entities.stream()
                .collect(Collectors.toMap(
                        QuantumEntity::getName,
                        e -> {
                            double v = e.getVibration();
                            if (v < 5) return "Calm";
                            else if (v < 10) return "Balanced";
                            else return "Radiant";
                        }
                ));

        System.out.println("Aura states: " + auraMap);
    }
}
