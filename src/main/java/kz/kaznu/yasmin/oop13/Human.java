package kz.kaznu.yasmin.oop13;

public class Human {
    private Transport currentTransport;
    private String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Transport getCurrentTransport() {
        return currentTransport;
    }

    public void sitOn(Transport transport) {
        if (transport == null) {
            System.out.println("Нельзя сесть на null.\n");
            return;
        }
        if (currentTransport != null) {
            System.out.println(name + " уже на " + currentTransport.getType() + ". Сначала нужно встать с него.\n");
            return;
        }
        currentTransport = transport;
        System.out.println(name + " сел на " + transport.getType() + ".\n");
    }

    public void getOff() {
        if (currentTransport == null) {
            System.out.println(name + " уже идет пешком.\n");
            return;
        }
        System.out.println(name + " встал с " + currentTransport.getType() + ".\n");
        currentTransport = null;
    }

    public boolean move(int distance, Terrain terrain) {
        if (distance < 0) {
            System.out.println("Расстояние не может быть отрицательным.\n");
            return false;
        }

        if (currentTransport == null) {
            System.out.println(name + " идет пешком " + distance + " км по " + terrain.getDisplayName() + ".\n");
            return true;
        }

        System.out.println(name + " пытается преодолеть " + distance + " км по " + terrain.getDisplayName() +
                " на " + currentTransport.getType() + ".");

        boolean success = currentTransport.move(distance, terrain);
        if (success) {
            System.out.println(name + " успешно добрался до места.\n");
        } else {
            System.out.println(name + " не удалось пройти этот участок.\n");
        }
        return success;
    }
}