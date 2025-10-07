package kz.kaznu.yasmin.oop13;

public class Horse implements Transport {
    private int energy;
    private final int energyPerKm;

    public Horse( int energy, int energyPerKm) {
        this.energy = energy;
        this.energyPerKm = energyPerKm;
    }
    public int getEnergy() {
        return energy;
    }
    @Override
    public String getType() {
        return "Лошадь";
    }


    @Override
    public boolean move(int distance, Terrain terrain) {
        if (terrain == Terrain.SWAMP) {
            System.out.println("Лошадь не может пройти по " + terrain.getDisplayName() + ".\n");
            return false;
        }
        int energyRequired = distance * energyPerKm;
        if (energy >= energyRequired ) {
            energy -= energyRequired;
            System.out.println("Лошадь прошла " + distance + " км по " + terrain.getDisplayName() +
                    ". Потрачено " + energyRequired + " ед. сил. Осталось: " + energy + "\n");
            return true;
        } else {
            System.out.println("Лошадь устала: нужно " + energyRequired +
                    " ед. сил, сейчас есть " + energy + "\n");
            return false;
        }
    }

}

