/**
 * Stores player stats (HP, attack) and handles the 3-slot inventory.
 */
public class Player {

    // Item constants to keep spelling consistent across all classes
    public static final String POTION = "Potion";
    public static final String WHETSTONE = "Whetstone";

    private String name;
    private int hp;
    private int maxHp;
    private int attack;
    private String[] inventory; // 3 slots; null represents an empty slot

    // Initializes the player with 40 HP, 5 attack, and 3 empty inventory slots
    public Player(String name) {
        this.name = name;
        this.maxHp = 40;
        this.hp = maxHp;
        this.attack = 5;
        this.inventory = new String[3];
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    // Lowers HP by amount, ensuring it never drops below 0
    public void takeDamage(int amount) {
        hp = hp - amount;
        if (hp < 0) {
            hp = 0;
        }
    }

    // Restores HP by amount, ensuring it never exceeds maxHp
    public void heal(int amount) {
        hp = hp + amount;
        if (hp > maxHp) {
            hp = maxHp;
        }
    }

    // Returns true if the player still has remaining HP
    public boolean isAlive() {
        return hp > 0;
    }

    // Places an item in the first available empty slot; returns false if full
    public boolean addItem(String item) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = item;
                return true;
            }
        }
        return false;
    }

    // Uses the item in slot 0-2, applies its effect, and clears the slot
    public boolean useItem(int slot) {
        if (slot < 0 || slot >= inventory.length || inventory[slot] == null) {
            return false;
        }

        String item = inventory[slot];
        switch (item) {
            case POTION:
                heal(15);
                System.out.println(name + " used a Potion and healed 15 HP! (HP: " + hp + "/" + maxHp + ")");
                break;
            case WHETSTONE:
                attack = attack + 2;
                System.out.println(name + " used a Whetstone! Attack increased to " + attack + ".");
                break;
            default:
                return false;
        }

        inventory[slot] = null;
        return true;
    }

    // Prints all 3 inventory slots numbered 1 to 3
    public void showInventory() {
        for (int i = 0; i < inventory.length; i++) {
            String display = (inventory[i] == null) ? "empty" : inventory[i];
            System.out.println((i + 1) + ". " + display);
        }
    }

    // Prints player name, HP, attack, and inventory (no gold)
    public void showStats() {
        System.out.println("=== PLAYER STATS ===");
        System.out.println("Name: " + name);
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Attack: " + attack);
        System.out.println("Inventory:");
        showInventory();
    }
}
