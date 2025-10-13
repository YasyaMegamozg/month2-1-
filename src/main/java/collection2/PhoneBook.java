package collection2;

import java.util.HashMap;
import java.util.Map;
import java.util.*;

public class PhoneBook {
    private Map<String, Set<Integer>> book = new HashMap<>();

    public void add(String name, int phoneNumber) {
        book.putIfAbsent(name, new HashSet<>());
        book.get(name).add(phoneNumber);
    }


    public Set<Integer> find(String name) {
        return book.getOrDefault(name, new HashSet<>());
    }

    public boolean containsPhoneNumber(int phoneNumber) {
        for (Set<Integer> numbers : book.values()) {
            if (numbers.contains(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    public void printAll() {
        for (Map.Entry<String, Set<Integer>> entry : book.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

    }
}
