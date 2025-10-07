package kz.kaznu.yasmin.oop13;

public class Bicycle implements Transport {

    @Override
    public String getType() {
        return "Велосипед";
    }

    @Override
    public boolean move(int distance, Terrain terrain) {
        if (terrain == Terrain.SWAMP) {
            System.out.println("Велосипед не может проехать по " + terrain.getDisplayName() + ".");
            return false;
        }
        System.out.println("Велосипед проехал " + distance + " км по " + terrain.getDisplayName() + ".");
        return true;
    }
}
