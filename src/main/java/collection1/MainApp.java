package collection1;

import java.util.ArrayList;
import java.util.Arrays;

public class MainApp {
    public static void main(String[] args) {
        diaposonOfNumbers(5, 10);
        System.out.println();
        System.out.println(sumNumbers());
        System.out.println();
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("До изменения: " + list);
        changeIndex(9, list);
        System.out.println("После изменения: " + list);
        System.out.println();
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1, 5, 8, 2, 9, 3));
        System.out.println("До изменения: " + list1);
        increaseNumber(3, list1);
        System.out.println("После изменения: " + list1);
        System.out.println();

        ArrayList<Worker> workers = new ArrayList<>(Arrays.asList(
                new Worker(25, "Masha"),
                new Worker(20, "Pasha"),
                new Worker(18, "Sasha"),
                new Worker(27, "Dasha")
        ));
        System.out.println(listOfName(workers));
        System.out.println(filterOfAge(workers, 21));
        checkAverageAge(workers,22);

        System.out.println("Самый молодой сотрудник: " + getYoungestWorker(workers));




    }

    public static void diaposonOfNumbers(int min, int max) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = min; i <= max; i++) {
            list.add(i);
        }
        System.out.println(list);
    }

    public static Integer sumNumbers() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 9, 2, 10, 4, 8));
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > 5) {
                sum += list.get(i);
            }
        }
        return sum;
    }

    public static void changeIndex(int number, ArrayList<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, number);
        }
    }

    public static void increaseNumber(int number, ArrayList<Integer> list1) {
        for (int i = 0; i < list1.size(); i++) {
            list1.set(i, list1.get(i) + number);
        }
    }

    public static ArrayList<String> listOfName(ArrayList<Worker> workers) {
        ArrayList<String> names = new ArrayList<>();
        for (int i = 0; i < workers.size(); i++) {
            names.add(workers.get(i).getName());
        }

        return names;
    }

    public static ArrayList<Worker> filterOfAge(ArrayList<Worker> workers, int min_age) {
        ArrayList<Worker> result = new ArrayList<>();

        for (int i = 0; i < workers.size(); i++) {
            if (workers.get(i).getAge() >= min_age) {
                result.add(workers.get(i));
            }
        }

        return result;
    }

    public static void checkAverageAge(ArrayList<Worker> workers, double minAverageAge) {
        int sum = 0;

        for (int i = 0; i < workers.size(); i++) {
            sum += workers.get(i).getAge();
        }

        double average = (double) sum / workers.size();

        if (average > minAverageAge) {
            System.out.println("Средний возраст сотрудников (" + average + ") больше " + minAverageAge);
        } else {
            System.out.println("Средний возраст сотрудников (" + average + ") не превышает " + minAverageAge);
        }
    }

    public static Worker getYoungestWorker(ArrayList<Worker> workers) {
        if (workers.isEmpty()) {
            return null;
        }

        Worker youngest = workers.get(0);

        for (int i = 1; i < workers.size(); i++) {
            if (workers.get(i).getAge() < youngest.getAge()) {
                youngest = workers.get(i);
            }
        }

        return youngest;
    }



}
