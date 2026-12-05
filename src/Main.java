import java.util.Scanner;



public class Main {

    // ang result na ipakita kung daog or not or nihawa
    private static final int LOST_GAME = 0;
    private static final int WON_GAME = 1;
    private static final int LEFT_GAME = 2;

    // Battle.fight return codes (Section 7: 0 = won, 1 = fled, 2 = lost)
    private static final int BATTLE_WON = 0;
    private static final int BATTLE_FLED = 1;
    private static final int BATTLE_LOST = 2;

    private static final int START_GAME = 1;
    private static final int HOW_TO_PLAY = 2;
    private static final int ABOUT_CREDITS = 3;
    private static final int QUIT_PROGRAM = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;
    // Title menu lang pakita hangtod mag no ang player to play again or mag quit
        do {
            int menu = titleMenu(sc);

            if (menu == QUIT_PROGRAM) {
                System.out.println("Goodbye.");
                return;
            }
            if (menu == HOW_TO_PLAY) {
                showHowToPlay();
                continue;
            }
            if (menu == ABOUT_CREDITS) {
                showCredits();
                continue;
            }

            int res = playGame(sc);
            showResult(res);
            playAgain = askPlayAgain(sc);
        } while (playAgain);
    }
    // ang flow sa game is: title menu to play the game to show result then last play again?
    private static int titleMenu(Scanner sc) {
        System.out.println();
        System.out.println("=== DUNGEON CRAWLER ===");
        System.out.println("1. Start");
        System.out.println("2. How to Play");
        System.out.println("3. About / Credits");
        System.out.println("4. Quit");
        return InputHelper.readInt(sc, 1, 4);
    }
// insturctions for the player before the game
    private static void showHowToPlay() {
        System.out.println();
        System.out.println("HOW TO PLAY");
        System.out.println("- You start with 40 HP, attack 5, and 3 inventory slots.");
        System.out.println("- A Potion heals 15 HP. A Whetstone adds 2 attack.");
        System.out.println("- Owning an item does nothing; you have to use it.");
        System.out.println("- The boss room is locked until 3 rooms are cleared.");
        System.out.println("- You cannot run away from the boss.");
        System.out.println("- If your HP reaches 0, the game is over.");
    }
// about the game ug kinsa ang naghimo
    private static void showCredits() {
        System.out.println();
        System.out.println("ABOUT / CREDITS");
        System.out.println("Dungeon Crawler is a console turn-based dungeon game.");
        System.out.println("IC-111 Programming Paradigms Final Project");
        System.out.println("Submitted to Professor Hermoso Tupas Jr.");
        System.out.println();
        System.out.println("Team 1:");
        System.out.println("- Geoff Consencino: Battle.java, Main.java, InputHelper.java, docs");
        System.out.println("- Eugene Jay Labra: Player.java");
        System.out.println("- Cynthric Lopez: Room.java, World.java");
        System.out.println("- Merry Claire Mamalias: Monster.java");
    }
 // if pildi or daog siya
    private static void showResult(int result) {
        System.out.println();
        if (result == WON_GAME) {
            System.out.println("*** YOU WIN! The Dungeon Lord is defeated. ***");
        } else if (result == LOST_GAME) {
            System.out.println("*** GAME OVER ***");
        } else {
            System.out.println("You step out of the dungeon. Your run is over.");
        }
    }

    private static boolean askPlayAgain(Scanner sc) {
        System.out.println("Play again?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        if (InputHelper.readInt(sc, 1, 2) == 2) {
            System.out.println("Thanks for playing.");
            return false;
        }
        return true;
    }

    private static int playGame(Scanner sc) {
        System.out.println();
        System.out.println("What is your name?");
        Player player = new Player(InputHelper.readText(sc));
        Room[] rooms = World.createRooms();

        int current = 0;
        int previous = 0;

        System.out.println("Welcome, " + player.getName() + ".");

        while (true) {
            Room room = rooms[current];

            System.out.println();
            System.out.println("--- " + room.getName() + " ---");
            System.out.println(room.getDescription());

            if (room.getMonster() != null && !room.isCleared()) {
                boolean canRun = (current != World.BOSS_ROOM);
                int battleRes = Battle.fight(player, room.getMonster(), canRun, sc);

                if (battleRes == BATTLE_LOST) {
                    return LOST_GAME;
                }
                if (battleRes == BATTLE_FLED) {
                    current = previous;
                    continue;
                }
                // battleRes == BATTLE_WON
                // kung daog mark ang room as cleared tas hatag loot
                room.setCleared();
                offerLoot(player, room, sc);
            }

            if (current == World.BOSS_ROOM && room.isCleared()) {
                return WON_GAME;
            }
// diria ang moves one move only
            System.out.println();
            System.out.println("What do you do?");
            System.out.println("1. Move");
            System.out.println("2. Use Item");
            System.out.println("3. View Stats");
            System.out.println("4. Quit");

            int choice = InputHelper.readInt(sc, 1, 4);

            if (choice == 1) {
                int chosen = World.chooseExit(rooms, current,
                        World.countCleared(rooms), sc);
                if (chosen != current) {
                    previous = current;
                    current = chosen;
                }
            } else if (choice == 2) {
                useItemOutOfBattle(player, sc);
            } else if (choice == 3) {
                player.showStats();
            } else {
                return LEFT_GAME;
            }
        }
    }
// diria ang loot stuffs like pick up and leave
    private static void offerLoot(Player player, Room room, Scanner sc) {
        String loot = room.getLoot();
        if (loot == null) {
            return;
        }

        System.out.println("The room holds a " + loot + ".");
        System.out.println("1. Take it");
        System.out.println("2. Leave it");

        if (InputHelper.readInt(sc, 1, 2) == 2) {
            System.out.println("You leave the " + loot + " behind.");
            return;
        }

        if (player.addItem(loot)) {
            System.out.println("You put the " + loot + " in your bag.");
        } else {
            System.out.println("Your bag is full, so you leave the " + loot + " behind.");
        }
    }
    // menu pakita slot 1 to 3 ( array kay 0-2). Enter 0 cancels
    private static void useItemOutOfBattle(Player player, Scanner sc) {
        player.showInventory();
        System.out.println("Which slot? (0 to cancel)");
        int slot = InputHelper.readInt(sc, 0, 3);

        if (slot == 0) {
            return;
        }
        if (!player.useItem(slot - 1)) {
            System.out.println("That slot is empty.");
        }
    }
}

