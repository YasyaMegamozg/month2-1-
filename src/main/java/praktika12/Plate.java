package praktika12;

public class Plate {
    private int maxAmountOfFodd;
    private int currentAmountOfFood;


    public Plate(int maxAmountOfFodd) {
        this.maxAmountOfFodd = maxAmountOfFodd;
        this.currentAmountOfFood = maxAmountOfFodd;
    }

    public void info() {
        System.out.println("Тарелка " + currentAmountOfFood + "/" + maxAmountOfFodd + " еды");
    }

    public void addFood(int amount) {
        currentAmountOfFood += amount;
        if (currentAmountOfFood > maxAmountOfFodd) {
            System.out.println("Превысили обьем еды " + amount + "/" + maxAmountOfFodd + " еды");
            System.out.println("тарелка пополнилась");
            currentAmountOfFood = maxAmountOfFodd;
        }
    }

    public boolean decreaseFood(int amount) {
        if (currentAmountOfFood - amount >= 0) {
            currentAmountOfFood -= amount;
            return true;
        } else {
            return false;
        }
    }
}
