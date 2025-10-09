package collection1;

import java.util.ArrayList;
import java.util.Arrays;

public class Worker {
    private int age;
    private String name;

    public Worker(int age, String name){
        this.age = age;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
