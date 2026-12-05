/**
 * PART 3 - Monster.java (kauban sa Battle.java (akoa)), na nasa repo na)
 * Owner: mamalias
 * Trabaho sa class nani: e stire ang stats sa isa ka monster (name, HP,
 * attack). Ang stats ay gikan sa mga parallel array sa ubos. Ang "type"
 * number kay ang index sa mga array. Wala nay menu or input diri
 *
 * NOTE: Wala na ang gold (kwarta sa player na feautr). Walay GOLD array & walang getGold().
 * Ang Battle.java ang magsusulat sa battle loop.
 */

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
