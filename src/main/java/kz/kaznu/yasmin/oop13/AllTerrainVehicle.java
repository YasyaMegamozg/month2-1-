package kz.kaznu.yasmin.oop13;

public class AllTerrainVehicle implements Transport {
    private double fuel;
    private final double consumptionPerKm;

    public AllTerrainVehicle(double fuel, double consumptionPerKm) {
        this.fuel = fuel;
        this.consumptionPerKm = consumptionPerKm;
    }

    public double getFuel() {
        return fuel;
    }

    @Override
    public String getType() {
        return "Вездеход";
    }

    @Override
    public boolean move(int distance, Terrain terrain) {
        double fuelRequired = distance * consumptionPerKm;
        if (fuel >= fuelRequired) {
            fuel -= fuelRequired;
            System.out.println("Вездеход проехал " + distance + " км по " + terrain.getDisplayName() +
                    ". Потрачено бензина " + fuelRequired + " л. Осталось " + fuel + "\n");
            return true;
        } else {
            System.out.println("В вездеходе недостаточно бензина: нужно " + fuelRequired +
                    " л, сейчас есть " + fuel + " л.\n");
            return false;
        }
    }


}

