# dungeon-crawler-team1
Team 1 Java final project, a console dungeon crawler

## How to run
Requires a Java Development Kit (JDK 8 or newer).

```bash
cd src
javac *.java
java Main
```

## How to play
- Type a menu number and press Enter at every prompt. Bad input is rejected and the menu asks again.
- The title menu shows `1. Start`, `2. How to Play`, `3. About / Credits`, and `4. Quit`.
- Choose `1. Start`, enter your name, then explore with `1. Move`.
- You start with 40 HP, attack 5, and 3 inventory slots. A Potion heals 15 HP (max 40); a Whetstone adds 2 attack. Items only work when you use them.
- In battle: `1. Attack`, `2. Use Item` (an empty slot costs no turn), `3. Run` (back to the previous room; the monster heals fully). You cannot run from the boss.
- Clear at least 3 rooms to unlock the Boss Chamber. Defeat the Dungeon Lord to win. If your HP reaches 0, the game is over and your final HP is shown.
- After the game ends, choose `1. Yes` to play again or `2. No` to exit.
