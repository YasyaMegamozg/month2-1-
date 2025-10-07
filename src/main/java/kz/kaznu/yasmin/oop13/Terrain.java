package kz.kaznu.yasmin.oop13;

public enum Terrain {
    FOREST("густому лесу"),
    PLAIN("равнине"),
    SWAMP("болоте");

    private final String displayName;

    Terrain(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
