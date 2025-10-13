package collection2;

public class MainApp {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("James", 5505);
        phoneBook.add("Emily", 3303);
        phoneBook.add("Michael", 7707);
        phoneBook.add("James", 5588);


        System.out.println("\nКаталог");
        phoneBook.printAll();
        System.out.println();

        System.out.println("Номера James: " + phoneBook.find("James"));
        System.out.println("Номера Emily: " + phoneBook.find("Emily"));
        System.out.println("Есть ли номер 7707: " + phoneBook.containsPhoneNumber(7707));
        System.out.println("Есть ли номер 9999: " + phoneBook.containsPhoneNumber(9999));

    }
}
