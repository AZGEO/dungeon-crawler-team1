# Java Technical Requirements Checklist

Use this checklist while developing and reviewing the program. The assignment specifically requires input/output, correct data types, repetition, selection statements, and arrays.

Status as of 2026-11-28: Player, Room, World, Battle, Main, and InputHelper are complete. **Monster.java is pending teammate completion**, so unchecked items below wait on it or on a full playtest.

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
- [ ] Loops do not run indefinitely by mistake. *(Waits on a full playtest after Monster.java is done.)*
- [ ] Loop boundaries are tested. *(The battle loop was only checked with a stand-in Monster.)*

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
- [x] Source code compiles without errors. *(2026-11-28: all 7 files compile with `javac -Xlint:all` on JDK 21, no warnings. Battles crash at runtime until Monster.java is done.)*
- [x] Class and variable names are understandable.
- [ ] Indentation and formatting are consistent. *(Team review pending.)*
- [ ] Repeated code is reduced where practical. *(Team review pending.)*
- [ ] Comments explain non-obvious logic rather than every line. *(Team review pending.)*
- [ ] No unfinished sections, accidental debug output, or obsolete code remain. *(Not yet: Monster.java has 5 TODO methods, and the TODO guide comments in the Room, World, and Monster headers still need cleanup.)*

## Evidence notes
Record where each required concept appears in the source code:

| Requirement | Class / method / section | Notes |
|---|---|---|
| Input and output | InputHelper.readInt / readText; Main menus; Battle.fight messages; Player.showStats | One Scanner is made in Main.main and passed everywhere. Every read uses nextLine(), so there is no leftover-newline bug. |
| Data types | Player (int hp, attack; String name); Room (boolean cleared); Battle (int result codes) | Item names use the Player.POTION / WHETSTONE constants. Integer.parseInt is wrapped in try/catch in readInt. |
| Repetition | Main.main do-while (play again); Main.playGame while loop; Battle.fight while (p.isAlive() && m.isAlive()); InputHelper while loops; for loops in World.countCleared, World.chooseExit, Player.addItem, Player.showInventory | Every loop ends on a return, a death, a flee, or valid input. |
| Selection statements | switch in Player.useItem; if/else in Main menus, Battle.fight choices and result, World.chooseExit boss lock | Run is only offered when canRun is true (never in the boss room). |
| Arrays | Player String[] inventory (3 slots, null = empty); World Room[] rooms (6); Room int[] exits; Monster NAMES / HP / ATTACK parallel arrays | Menus show slots 1-3 and code subtracts 1 for the 0-2 index. |
