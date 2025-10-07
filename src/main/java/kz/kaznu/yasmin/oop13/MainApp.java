package kz.kaznu.yasmin.oop13;

public class MainApp {
        public static void main(String[] args) {
            Human human = new Human("Абай");

            Car car = new Car(10.0, 0.8);
            AllTerrainVehicle vez = new AllTerrainVehicle (20.0, 1.2);
            Horse horse = new Horse( 50, 1);
            Bicycle bike = new Bicycle();

            human.move(3, Terrain.PLAIN);
            System.out.println();

            human.sitOn(car);
            human.sitOn(horse);
            human.move(5, Terrain.PLAIN);
            human.move(10, Terrain.FOREST);
            human.move(5, Terrain.SWAMP);
            human.getOff();
            System.out.println();

            human.sitOn(vez);
            human.move(15, Terrain.SWAMP);
            human.getOff();
            System.out.println();

            human.sitOn(horse);
            human.move(20, Terrain.FOREST);
            human.move(40, Terrain.PLAIN);
            human.getOff();
            System.out.println();

            human.sitOn(bike);
            human.move(5, Terrain.PLAIN);
            human.move(2, Terrain.SWAMP);
            human.getOff();
        }
    }

