package kz.kaznu.yasmin.oop13;

public class Car implements Transport {
    private double fuel; // литры
    private final double consumptionPerKm;

    public Car(double fuel, double consumptionPerKm) {
        this.fuel = fuel;
        this.consumptionPerKm = consumptionPerKm;
    }

    public double getFuel() {
        return fuel;
    }

    @Override
    public String getType() {
        return "Машина";
    }

    @Override
    public boolean move(int distance, Terrain terrain) {
        if (terrain == Terrain.FOREST || terrain == Terrain.SWAMP) {
            System.out.println("Машина не может ездить по " + terrain.getDisplayName() + ".\n");
            return false;
        }

        double fuelRequired = distance * consumptionPerKm;
        if (fuel >= fuelRequired) {
            fuel -= fuelRequired;
            System.out.println("Машина проехала " + distance + " км по " + terrain.getDisplayName() +
                    ". Потрачено бензина " + fuelRequired + " л. Осталось " + fuel + "\n");
            return true;
        } else {
            System.out.println("В машине недостаточно бензина: нужно " + fuelRequired +
                    " л, сейчас есть " + fuel + " л.\n");
            return false;
        }
    }

}
