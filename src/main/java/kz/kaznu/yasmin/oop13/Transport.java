package kz.kaznu.yasmin.oop13;

public interface Transport  {
    String getType();
    boolean move(int distance, Terrain terrain);
}
