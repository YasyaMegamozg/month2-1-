package algorithm;

import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        Tree structure = new Tree("Университет");

        Tree branch1 = new Tree("факультет1");
        Tree branch2 = new Tree("факультет2");
        Tree branch3 = new Tree("факультет3");

        Tree group11 = new Tree("Группа 1.1");
        Tree group12 = new Tree("Группа 1.2");
        Tree group21 = new Tree("Группа 2.1");
        Tree group22 = new Tree("Группа 2.2");
        Tree group31 = new Tree("Группа 3.1");
        Tree group32 = new Tree("Группа 3.2");

        structure.children = List.of(branch1, branch2, branch3);
        branch1.children = List.of(group11,group12);
        branch2.children = List.of(group21,group22);
        branch3.children = List.of(group31,group32);

        structureOfTree(structure, " ");
    }

    public static void structureOfTree(Tree item, String prefix) {
        System.out.println( prefix + "-> " + item.getName());
        for (Tree child : item.getChildren()) {
            structureOfTree(child, prefix + "\t");
        }
    }
}
