# Java Technical Requirements Checklist

Use this checklist while developing and reviewing the program. The assignment specifically requires input/output, correct data types, repetition, selection statements, and arrays.

Status as of 2026-12-05: all 7 classes (Player, Room, World, Monster, Battle, Main, and InputHelper) are complete, the full playtest passed, and every item below is done.

## 1. Input and output
- [x] The program accepts user input where needed.
- [x] Prompts explain what the user should enter.
- [x] Output is readable and clearly identifies results or program status.
- [x] Invalid or unexpected input is handled appropriately.
- [x] The program communicates how the user can proceed or exit.

Possible Java tools: `Scanner`, `System.out.print()`, and `System.out.println()`.

## 2. Data types
- [x] Each variable uses an appropriate data type.
- [x] Numeric values are not unnecessarily stored as text.
- [x] Text values use `String` where appropriate.
- [x] Boolean values use `boolean` where appropriate.
- [x] Array element types match the values stored in them.
- [x] Conversions are handled safely when needed.

## 3. Repetition / loops
- [x] At least one appropriate loop is used.
- [x] Repetition has a clear stopping condition.
- [x] The user can repeat relevant interactions if the project requires it.
- [x] Loops do not run indefinitely by mistake. *(Full playtest passed on 2026-12-05: every battle, menu, and Play again loop ended as expected.)*
- [x] Loop boundaries are tested. *(Full playtest on 2026-12-05 with the real Monster.java: battles end on a win, a loss at exactly 0 HP, a loss where damage exceeds HP, and Run.)*

Possible Java tools: `for`, `while`, and `do-while`.

## 4. Selection statements
- [x] The program makes decisions based on conditions or user choices.
- [x] All expected branches have been considered.
- [x] A default or invalid-choice path is provided where appropriate.
- [x] Conditions are logically correct.

Possible Java tools: `if`, `else if`, `else`, and `switch`.

## 5. Arrays
- [x] At least one array is meaningfully used.
- [x] Array size and indexing are handled correctly.
- [x] Values are stored in and retrieved from the array as intended.
- [x] Loops do not access indexes outside the array's bounds.
- [x] Empty or unused positions are handled appropriately, if applicable.

## 6. Final code review
- [x] Source code compiles without errors. *(2026-12-05: all 7 files compile with `javac -Xlint:all` on JDK 21, no warnings, and battles run without errors.)*
- [x] Class and variable names are understandable.
- [x] Indentation and formatting are consistent. *(Reviewed by the team on 2026-12-05.)*
- [x] Repeated code is reduced where practical. *(Reviewed by the team on 2026-12-05.)*
- [x] Comments explain non-obvious logic rather than every line. *(Reviewed by the team on 2026-12-05.)*
- [x] No unfinished sections, accidental debug output, or obsolete code remain. *(2026-12-05: no TODOs remain in src/; Monster.java is complete and its TODO guide comments were removed.)*

## Evidence notes
Record where each required concept appears in the source code:

Line numbers match the final source on 2026-12-05.

| Requirement | Class / method / section | Notes |
|---|---|---|
| Input and output | **Input:** `Main.main` creates the only Scanner (Main.java:23); `InputHelper.readInt` (InputHelper.java:13) and `InputHelper.readText` (InputHelper.java:45) read each line with `nextLine()`. Called from `Main.titleMenu` (Main.java:55), `Main.playGame` (Main.java:109, 152), `Main.askPlayAgain` (Main.java:99), `Main.offerLoot` (Main.java:181), `Main.useItemOutOfBattle` (Main.java:196), `Battle.fight` (Battle.java:38, 49), `World.chooseExit` (World.java:60). **Output:** `Main.titleMenu`, `Main.showHowToPlay` (Main.java:58), `Main.showCredits` (Main.java:69), `Main.showResult` (Main.java:83); final HP on defeat in `Battle.fight` (Battle.java:76); HP display in `Battle.fight` (Battle.java:26); `Player.showStats` (Player.java:106); `Player.showInventory` (Player.java:98). | Reading whole lines avoids the leftover-newline bug (TC-03 passed). Bad input prints a reason and asks again (TC-01, TC-02 passed). `hasNextLine()` checks (InputHelper.java:15, 47) exit cleanly if input ends. |
| Data types | **int:** `Player` hp, maxHp, attack (Player.java:11-13); `Battle.fight` damage (Battle.java:42); result-code constants (Main.java:8-20; Battle `WON` / `FLED` / `LOST`). **String:** `Player` name (Player.java:10); `Room` name, description, loot (Room.java:5-6, 9); `Player.POTION` / `WHETSTONE` constants. **boolean:** `Room` cleared (Room.java:10); `canRun` parameter of `Battle.fight` (Battle.java:19); `playAgain` in `Main.main`; return types of `isAlive`, `addItem`, `useItem`. **Object:** `Room` monster (Room.java:8). | Safe conversion: `Integer.parseInt` inside try/catch `NumberFormatException` (InputHelper.java:29-30). Damage uses an explicit `(int)` cast of `Math.random() * 3` (Battle.java:42). |
| Repetition | **do-while:** play-again loop in `Main.main` (Main.java:26-45). **while:** game loop in `Main.playGame` (Main.java:117); battle loop `while (p.isAlive() && m.isAlive())` in `Battle.fight` (Battle.java:24); input-retry loops in `InputHelper.readInt` (InputHelper.java:14) and `readText` (InputHelper.java:46). **for:** `Player.addItem` (Player.java:64); `Player.showInventory` (Player.java:99); `World.countCleared` for-each (World.java:42); `World.chooseExit` exit menu (World.java:56). | Stops: the game loop returns on win, loss, or quit; the battle loop ends on a death or `return FLED`; input loops return on valid input. |
| Selection statements | **switch:** item effects in `Player.useItem` (Player.java:80-85, `case POTION` / `case WHETSTONE`). **if / else if / else:** title choices (Main.java:29, 33, 37); battle result (Main.java:128, 131); boss win check (Main.java:141); action menu (Main.java:154-166); result screen (Main.java:85-87); loot take/leave and full bag (Main.java:173, 181, 186); battle menu and Run shown only when `canRun` (Battle.java:33, 40, 45); win/loss (Battle.java:71); boss lock `chosen == BOSS_ROOM && clearedCount < ROOMS_TO_UNLOCK` (World.java:63); range check (InputHelper.java:35); HP limits (Player.java:44, 52). | Invalid choices can't reach these branches because `readInt` limits the range first. Using an empty slot is handled at Player.java:75, Battle.java:51, and Main.java:201. |
| Arrays | `String[] inventory = new String[3]` in `Player` (Player.java:14, 22); `Room[] rooms = new Room[6]` in `World.createRooms` (World.java:13); `int[] exits` in `Room` (Room.java:7), read in `World.chooseExit` (World.java:56-61); parallel arrays `NAMES`, `HP`, `ATTACK` in `Monster` (Monster.java:15-21). | `null` marks an empty inventory slot (Player.java:65, 75). Bounds check `slot < 0 \|\| slot >= inventory.length` (Player.java:75). Menus show 1-3 and code subtracts 1 (Battle.java:51, Main.java:201). |
