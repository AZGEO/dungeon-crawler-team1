import java.util.Scanner;

/** Maghimo sa mga rooms sa dungeon ug mag-manage sa progression sa player. */
public class World {

    // Ang boss naa sa room 5, ma-unlock ni after ma-clear ang 3 ka rooms.
    public static final int BOSS_ROOM = 5;
    public static final int ROOMS_TO_UNLOCK = 3;

    // Maghimo sa 6 ka rooms according sa map sa PROGRAM_DESIGN.md.

    public static Room[] createRooms() {
        Room[] rooms = new Room[6];

        rooms[0] = new Room("Entrance Hall",
                "A cold stone hall with two doorways.",
                new int[]{1, 2}, null, null);
        rooms[1] = new Room("Armory",
                "Rusty weapons hang on the walls.",
                new int[]{0, 3}, new Monster(0), Player.POTION);
        rooms[2] = new Room("Crypt",
                "A quiet crypt lined with ancient stone coffins.",
                new int[]{0, 4}, new Monster(1), Player.WHETSTONE);
        rooms[3] = new Room("Library",
                "Dusty bookshelves fill this silent library.",
                new int[]{1, 4, 5}, new Monster(2), Player.POTION);
        rooms[4] = new Room("Cellar",
                "A damp cellar stretches beneath the dungeon.",
                new int[]{2, 3, 5}, new Monster(3), Player.POTION);
        rooms[5] = new Room("Boss Chamber",
                "The Dungeon Lord waits in the heart of the dungeon.",
                new int[]{3, 4}, new Monster(4), null);

        return rooms;
    }

    // Mag count sa mga rooms na naclear sa player
    // also mao ni maging basis para macheck if pwde na i fight sa player ang boss

    public static int countCleared(Room[] rooms) {
        int count = 0;
        for (Room room : rooms) {
            if (room.isCleared()) {
                count++;
            }
        }
        return count;
    }

    // I-display ang available exits ug i-return ang room number nga gipili sa player.
    public static int chooseExit(Room[] rooms, int current, int clearedCount,
                                 Scanner sc) {
        int[] exits = rooms[current].getExits();

        // Ang menu/room choice magsugod sa 1, pero ang room index magsugod sa 0.
        for (int i = 0; i < exits.length; i++) {
            System.out.println((i + 1) + ". " + rooms[exits[i]].getName());
        }

        int choice = InputHelper.readInt(sc, 1, exits.length);
        int chosen = exits[choice - 1];
        // Kung locked pa ang boss room, magstay ang player sa current room kung asa iyang recent room.
        if (chosen == BOSS_ROOM && clearedCount < ROOMS_TO_UNLOCK) {
            System.out.println("Boss Chamber is locked. Clear at least "
                    + ROOMS_TO_UNLOCK + " rooms first.");
            return current;
        }
        return chosen;
    }
}