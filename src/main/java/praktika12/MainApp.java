package praktika12;

public class MainApp {
    public static void main(String[] args) {
        Plate plate = new Plate(10); // тарелка на 10 еды
        Cat[] cats = {
                new Cat("Барсик", 5),
                new Cat("Мурзик", 7),
                new Cat("Снежок", 4),
                new Cat("Том", 6)
        };
        plate.info();
        System.out.println(" ");
        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(plate);
        }
        System.out.println(" ");
        plate.info();
        System.out.println(" ");
        for (int i = 0; i < cats.length; i++) {
            cats[i].info();
        }
        System.out.println(" ");
        System.out.println("---- Досыпаем еду ----");
        plate.addFood(9);
        plate.info();
        System.out.println(" ");
        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(plate);
        }
        System.out.println(" ");
        plate.info();
        System.out.println("---- Досыпаем еду ----");
        plate.addFood(15);
        plate.info();
    }
}