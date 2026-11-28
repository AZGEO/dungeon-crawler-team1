/** Mag-store sa info ug status sa usa ka room sa world. */
public class Room {

    // Room details ug indexes sa mga rooms.
    private String name;
    private String description;
    private int[] exits;
    private Monster monster;
    private String loot;
    private boolean cleared;

    // Ang new room magsugod nga wala pa ma-clear.
    public Room(String name, String description, int[] exits,
                Monster monster, String loot) {
        this.name = name;
        this.description = description;
        this.exits = exits;
        this.monster = monster;
        this.loot = loot;
        this.cleared = false;
    }

    // I-return ang room name para ma-display sa exit menu.
    public String getName() {

        return name;
    }

    // I-return ang description sa room para makita sa player.
    public String getDescription() {
        return description;
    }

    // I-return ang indexes sa rooms nga pwde adtoan sa player.
    public int[] getExits() {

        return exits;
    }

    // I-return ang monster; null kung walay monster sa room.
    public Monster getMonster() {

        return monster;
    }

    // I-return ang loot; null kung walay loot sa room.
    public String getLoot() {

        return loot;
    }

    // I-check kung cleared na ba ang room.
    public boolean isCleared() {

        return cleared;
    }

    // I-set nga cleared na ang room.
    public void setCleared() {

        cleared = true;
    }
}