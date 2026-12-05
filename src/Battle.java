import java.util.Scanner;

/**
 * Ang turn-based battle loop.
 * Player vs monster hangtod naay mamatay or mudagan ang player.
 */
public class Battle {

    // Result codes returned by fight().
    public static final int WON = 0;
    public static final int FLED = 1;
    public static final int LOST = 2;

    /**
     * Run one battle to its end.
     * Returns WON (0), FLED (1), or LOST (2).
     * canRun is false only in the boss room.
     */
    public static int fight(Player p, Monster m, boolean canRun, Scanner sc) {
        System.out.println();
        System.out.println("A " + m.getName() + " appears!");

        // loop ra hangtod naay usa mamatay
        while (p.isAlive() && m.isAlive()) {
            System.out.println();
            System.out.println(p.getName() + " HP: " + p.getHp() + "/" + p.getMaxHp());
            System.out.println(m.getName() + " HP: " + m.getHp());
            System.out.println("1. Attack");
            System.out.println("2. Use Item");

            // ang Run kay ipakita ra if dili boss
            int maxChoice = 2;
            if (canRun) {
                System.out.println("3. Run");
                maxChoice = 3;
            }

            int choice = InputHelper.readInt(sc, 1, maxChoice);

            if (choice == 1) {
                // attack plus random 0 to 2
                int damage = p.getAttack() + (int) (Math.random() * 3);
                m.takeDamage(damage);
                System.out.println("You hit the " + m.getName() + " for " + damage + " damage.");
            } else if (choice == 2) {
                // menu 1 to 3 pero array kay 0 to 2 so minus 1
                p.showInventory();
                System.out.println("Which slot?");
                int slot = InputHelper.readInt(sc, 1, 3);

                if (!p.useItem(slot - 1)) {
                    // empty slot, walay turn na mawala so balik ra sa menu
                    System.out.println("That slot is empty. Choose again.");
                    continue;
                }
            } else {
                // nidagan, full heal ang monster
                m.resetHp();
                System.out.println("You run back the way you came.");
                return FLED;
            }

            // monster turn, if buhi pa siya
            if (m.isAlive()) {
                p.takeDamage(m.getAttack());
                System.out.println("The " + m.getName() + " hits you for " + m.getAttack() + " damage.");
            }
        }

        // check kinsa ang nadaog
        if (p.isAlive()) {
            System.out.println("You defeated the " + m.getName() + "!");
            return WON;
        } else {
            System.out.println("You were defeated by the " + m.getName() + ".");
            System.out.println("Final HP: " + p.getHp() + "/" + p.getMaxHp());
            return LOST;
        }
    }
}
