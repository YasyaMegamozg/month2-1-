
package praktika12;

public class Cat {
    private String name;
    private int appetite;
    private boolean satiety;

    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        this.satiety = false;
    }
    public int getAppetite() {
        return appetite;
    }
    public void setSatiety(boolean satiety) {
        this.satiety = satiety;
    }
    public String getName() {
        return name;
    }

    public void info() {
        System.out.println(name + " сытость: " + satiety);
    }
    public void eat(Plate p) {
        if (p.decreaseFood(appetite)) {
            satiety = true;
            System.out.println(name + " поел.");
        } else {
            System.out.println(name + " не смог поесть, мало еды " );
        }
    }
}
