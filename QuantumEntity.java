package org.example;

public abstract class QuantumEntity {
    protected String name;
    protected double vibration;

    public QuantumEntity(String name, double vibration  ) {
        this.name = name;
        this.vibration = vibration;
    }

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public double getVibration() {return vibration;}
    public void setVibration(double vibration) {this.vibration = vibration;}

    public abstract void update();
    public abstract void describe();
}
