# Project Requirements and Planning

## 1. Assignment summary
Team 1 must create a group final programming project using Java. The project may take the form of a game with levels/series, a story-based program, or another suitable Java application intended to make something easier for users.

**Submission deadline:** Before December 5, 2026.

## 2. Required technical concepts
The project must demonstrate all of the following:

1. **Input and output statements** — accept appropriate user input and display clear output.
2. **Correct data types** — choose data types that match the values being stored and processed.
3. **Repetition** — use loops to repeat appropriate actions and allow users to repeat relevant interactions.
4. **Selection statements** — use conditional logic such as `if`, `else if`, `else`, or `switch` where appropriate.
5. **Arrays** — use arrays to store and work with related values.

See `TECHNICAL_CHECKLIST.md` for a more detailed review.

## 3. Project functionality
The completed application should:
- Start and run as intended.
- Present understandable prompts and outputs.
- Handle expected user choices and inputs.
- Provide a clear way to continue, repeat, or finish the experience where appropriate.
- Avoid crashes or incorrect behavior during normal use.
- Include instructions sufficient for another person to run and use it.

The exact features depend on the concept selected by the group and must be documented here once decided.

## 4. Project definition — complete as a group
- **Project title:** Dungeon Crawler (the title shown on the in-game title menu; a final title and story theme are still a group decision, PROGRAM_DESIGN.md Section 11)
- **Project category:** Game (console dungeon crawler)
- **Problem or user need addressed:** A short, replayable game that runs in any Java console, with no graphics or extra setup. The player makes simple choices through numbered menus that reject bad input, so a full run takes a few minutes and is hard to break by mistyping.
- **Target users:** Classmates, the instructor, and casual players who want a quick turn-based game and are comfortable typing menu numbers in a console. No gaming or programming knowledge is needed.
- **Main objective:** Explore a 6-room dungeon, clear at least 3 monster rooms to unlock the Boss Chamber, and defeat the Dungeon Lord before HP reaches 0. The game also demonstrates input/output, data types, repetition, selection statements, and arrays.
- **Feature list:**
  1. Title menu: Start, How to Play, About / Credits, Quit.
  2. Player name entry; the player starts with 40 HP, attack 5, and 3 empty inventory slots.
  3. 6-room map (Entrance Hall, Armory, Crypt, Library, Cellar, Boss Chamber); the player picks which connected room to enter next.
  4. Turn-based battles with 1. Attack, 2. Use Item, 3. Run. Player damage is attack plus a random 0 to 2.
  5. Four monsters (Goblin, Skeleton, Bat, Ghoul) and the boss, the Dungeon Lord.
  6. Running returns the player to the previous room and fully heals the monster. The boss cannot be escaped by the player.
  7. Loot after winning a fight: Potion (heals 15 HP) and Whetstone (+2 attack). The player can take or leave it, and a full bag is handled.
  8. 3-slot inventory usable in or out of battle. Picking an empty slot costs no turn.
  9. Boss Chamber stays locked until 3 rooms are cleared.
  10. Cleared rooms stay cleared and do not start another battle.
  11. Action menu: Move, Use Item, View Stats, Quit.
  12. Win screen when the boss is defeated; Game Over screen when HP reaches 0.
  13. Play again, which rebuilds the player and the rooms from scratch.
  14. Every menu rejects letters, symbols, blank lines, and out-of-range numbers, and asks again.
- **User instructions:**
  1. Install a Java Development Kit (JDK 8 or newer) so `javac` and `java` work in a terminal.
  2. Open a terminal in the project's `src` folder.
  3. Compile: `javac *.java`
  4. Run: `java Main`
  5. Type a menu number and press Enter at every prompt. Letters, blank lines, and out-of-range numbers are rejected, and the menu asks again.
  6. The title menu shows `1. Start`, `2. How to Play`, `3. About / Credits` (project and team info), and `4. Quit`. Choose `1. Start`, type your name, then explore with `1. Move`. Use `2. Use Item` to drink a Potion (+15 HP, max 40) or apply a Whetstone (+2 attack), and `3. View Stats` to check HP, attack, and inventory.
  7. In a battle choose `1. Attack`, `2. Use Item` (an empty slot costs no turn), or `3. Run` (returns you to the previous room; the monster heals fully). You cannot run from the boss.
  8. Clear at least 3 rooms to unlock the Boss Chamber, then defeat the Dungeon Lord to win. If your HP reaches 0, the game is over and your final HP is shown.
  9. After a win or loss, choose `1. Yes` to play again from scratch or `2. No` to exit. `4. Quit` in the action menu ends the current run.

## 5. Quality expectations
The rubric assesses:
- **Functionality:** required features are implemented and work reliably.
- **Software design and code quality:** code is organized, efficient, readable, and maintainable.
- **Team collaboration:** all members contribute and communicate effectively.
- **Timeliness:** deliverables are submitted by the deadline.

Aim for the exemplary standard: a complete, reliable application; organized and readable code; active contribution from every member; and on-time submission.

## 6. Scope control
Do not add features merely to make the project larger. Prioritize a working, tested program that clearly demonstrates every required Java concept. Record any agreed changes to the project scope here.

| Date | Change | Reason | Effect on the program |
|---|---|---|---|
| Nov 5, 2026 | Removed the Gold feature (agreed by the whole group) | Gold had no gameplay use | Removed the Player gold stat, `addGold`, `getGold`, the Monster gold reward, the `GOLD` array, and gold in View Stats. Recorded in the PROGRAM_DESIGN.md change log. The code has no gold logic left; it appears only in comments in Player.java and Monster.java saying it was removed. |
