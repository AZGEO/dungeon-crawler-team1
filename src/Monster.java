/**
 * PART 3 - Monster.java (kauban sa Battle.java (akoa)), na nasa repo na)
 * Owner: mamalias
 * Trabaho sa class nani: e stire ang stats sa isa ka monster (name, HP,
 * attack). Ang stats ay gikan sa mga parallel array sa ubos. Ang "type"
 * number kay ang index sa mga array. Wala nay menu or input diri
 *
 * Ang mga "STARTER" kay tapos na. Ang mga "TODO" may ikaw ang magbutang.
 * Ayaw jud baguhi ang pangalan at parameters sa mga method pls
 * idelete ang guide comments nani ug at e swap ang sarili nimong short comment
 * bago mag-commit.
 *
 * NOTE: Wala na ang gold (kwarta sa player na feautr). Walay GOLD array & walang getGold().
 * Ang Battle.java ang magsusulat sa battle loop.
 */

// btw TODO kay simply mga method na wala pa nabuhat. 
    // Ang "throw new UnsupportedOperationException(...)" kay ginabutang nako
// *aron mo-error ang program kung gamiton na ang method nga wala pa nahuman.
// * Ang error mo-ingon unsa nga method ang kulang.
//UNSAON NI PAGHUMAN:
// * 1. Basaha ang hint sa taas sa method
// * 2. idelete ang throw nga linya
// * 3. Isulat ang imong kaugalingong code
// * 4. idelete pud ang TODO nga comment kung humana 
 // * Kung naay TODO nga nahabilin sa katapusan, dili mo-gana ang program
// Pangitaa ang "TODO" na nabilin (Ctrl+Shift+F sa IntelliJ if mag search)
public class Monster {

    //monster types
    private static final String[] NAMES = {
        "Goblin", "Skeleton", "Bat", "Ghoul", "Dungeon Lord"
    };

    //monster status
    private static final int[] HP = {12, 15, 10, 20, 35};
    private static final int[] ATTACK = {3, 4, 5, 5, 6};

    private String name;
    private int hp;
    private int maxHp;
    private int attack;

    public Monster(int type) {
        if (type < 0 || type >= NAMES.length) {
            throw new IllegalArgumentException("Invalid monster type!");
        }

        this.name = NAMES[type];
        this.maxHp = HP[type];
        this.hp = maxHp;
        this.attack = ATTACK[type];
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

    public void takeDamage(int amount) {
        if (amount < 0) {
            return;
        }

        hp -= amount;

        if (hp < 0) {
            hp = 0;
        }
    }

    
    public void heal(int amount) {
        if (amount < 0 || !isAlive()) {
            return;
        }

        hp += amount;

        if (hp > maxHp) {
            hp = maxHp;
        }
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public boolean isDefeated() {
        return hp == 0;
    }

    public void resetHp() {
        hp = maxHp;
    }

    //Monster status in encounter
    public void displayInfo() {
        System.out.println("========================");
        System.out.println("Monster: " + name);
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Attack: " + attack);
        System.out.println("Status: " + (isAlive() ? "Alive" : "Defeated"));
        System.out.println("========================");
    }

    //monster attacks the player
    public void attackPlayer(Player player) {
        if (isAlive()) {
            player.takeDamage(attack);
            System.out.println(name + " attacks the player!");
            System.out.println("Damage dealt: " + attack);
        } else {
            System.out.println(name + " is already defeated!");
        }
    }
}
