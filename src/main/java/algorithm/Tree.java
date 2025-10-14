package algorithm;

import java.util.ArrayList;
import java.util.List;

public class Tree {
    private String name;
    List<Tree> children = new ArrayList<>();

    public Tree(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Tree> getChildren() {
        return children;
    }
}
