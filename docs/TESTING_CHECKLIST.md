# Testing Plan and Test-Case Record

## Purpose
Test the completed Java program before submission. The instructor's instructions require screenshots of test cases, collected into one PDF or included in the ZIP folder.

## General testing checklist
- [x] Program launches successfully.
- [x] Main screen or starting interaction appears correctly.
- [x] Each implemented feature is tested.
- [x] Expected user inputs produce expected results.
- [x] Invalid inputs are handled appropriately.
- [x] Each important selection/decision path is tested.
- [x] Repetition and exit behavior are tested.
- [x] Array-related behavior is tested.
- [x] Program can complete a normal run without crashing.
- [x] Program can be restarted and tested again.

## Test-case template

Create one entry for each meaningful test.

Cases TC-01 to TC-10 come from docs/PROGRAM_DESIGN.md Section 9. TC-01 to TC-03 were run in the console on 2026-11-28 by piping the inputs into `java Main`. TC-04 to TC-10 were run on 2026-12-05, after Monster.java was finished, in one full playthrough driven by a script that read the game's output and answered each menu (battle damage is random, so fixed piped input cannot be used). Test-case screenshots are in `screenshots/09-test-cases/` and combined in `screenshots/Team1_TestCases.pdf`.

| Field | Details |
|---|---|
| Test case ID | TC-01 |
| Feature / area | Input validation (InputHelper.readInt) |
| Purpose | Letters and symbols are rejected at a menu |
| Preconditions | Title menu is showing |
| Test input / action | Enter `abc`, then `#!`, then `2` |
| Expected result | Each bad entry prints an error and asks again; `2` opens How to Play |
| Actual result | Printed `"abc" is not a whole number. Try again.` and `"#!" is not a whole number. Try again.`, then showed a How to Play |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc 1-2.jpg` (shared with TC-02) |

| Field | Details |
|---|---|
| Test case ID | TC-02 |
| Feature / area | Input validation (InputHelper.readInt) |
| Purpose | Blank lines and out-of-range numbers are rejected |
| Preconditions | Title menu is showing |
| Test input / action | Enter a blank line, then `9`, then `0`, then `1` |
| Expected result | Blank asks for a number; 9 and 0 ask for 1 to 4; `1` starts the game |
| Actual result | Printed `Please type a number.`, then `Please choose a number from 1 to 4.` twice, then asked for the name (re-run 2026-12-05 after About / Credits was added to the title menu) |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc 1-2.jpg` (shared with TC-01) |

| Field | Details |
|---|---|
| Test case ID | TC-03 |
| Feature / area | Leftover newline (InputHelper.readText after readInt) |
| Purpose | Reading a name right after a menu number does not skip the name |
| Preconditions | Title menu is showing |
| Test input / action | Enter `1` (Start), then a blank name, then `Hero` |
| Expected result | The name prompt waits for input; blank is rejected; `Hero` is accepted |
| Actual result | Printed `Please type something.`, then `Welcome, Hero.` |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc3.jpg` |

| Field | Details |
|---|---|
| Test case ID | TC-04 |
| Feature / area | HP limits (Player.takeDamage, Player.heal) |
| Purpose | HP never drops below 0 and a Potion never heals above 40 |
| Preconditions | Player holds a Potion; Monster.java finished |
| Test input / action | Use a Potion at 35/40 HP; then lose a battle |
| Expected result | HP shows 40/40 after the Potion; HP shows 0 at Game Over, never negative |
| Actual result | Potion used at 37/40 printed `Dunong used a Potion and healed 15 HP! (HP: 40/40)` (tc4.jpg). In the boss battle at 3/40 HP the Dungeon Lord hit for 6, then the game printed `You were defeated by the Dungeon Lord.` and `Final HP: 0/40`: damage exceeded the HP left and HP stopped at 0 (tc4-gameover.png) |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc4.jpg` (Potion cap), `screenshots/09-test-cases/tc4-gameover.png` (Final HP: 0/40) |

| Field | Details |
|---|---|
| Test case ID | TC-05 |
| Feature / area | Inventory full (Main.offerLoot, Player.addItem) |
| Purpose | Loot is refused safely when all 3 slots are used |
| Preconditions | 3 items already held; Monster.java finished |
| Test input / action | Clear a fourth room and choose `1. Take it` |
| Expected result | Prints `Your bag is full, so you leave the ... behind.`; inventory unchanged |
| Actual result | Holding Potion, Potion, Potion, won a room and chose `1. Take it` for the Whetstone: printed `Your bag is full, so you leave the Whetstone behind.`; Use Item still listed `1. Potion`, `2. Potion`, `3. Potion` (tc5.jpg) |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc5.jpg` |

| Field | Details |
|---|---|
| Test case ID | TC-06 |
| Feature / area | Empty slot (Player.useItem, Main.useItemOutOfBattle, Battle.fight) |
| Purpose | Using an empty slot does nothing and costs no battle turn |
| Preconditions | Inventory empty |
| Test input / action | Outside battle: action menu `2`, slot `1`. In battle: `2`, slot `1` |
| Expected result | Prints that the slot is empty; in battle the monster does not attack and the menu shows again |
| Actual result | Outside battle: printed `That slot is empty.` and went back to the room. In battle (Goblin): printed `That slot is empty. Choose again.`, no monster attack, menu shown again with HP still 40/40 |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc6.jpg` (in battle), `screenshots/09-test-cases/tc6-outside-battle.png` (outside battle) |

| Field | Details |
|---|---|
| Test case ID | TC-07 |
| Feature / area | Boss lock (World.chooseExit) |
| Purpose | The Boss Chamber cannot be entered before 3 rooms are cleared |
| Preconditions | Player in Library or Cellar with fewer than 3 rooms cleared; Monster.java finished |
| Test input / action | Move, then choose Boss Chamber |
| Expected result | Prints `Boss Chamber is locked. Clear at least 3 rooms first.`; player stays in the same room |
| Actual result | From the Library with 2 rooms cleared, printed `Boss Chamber is locked. Clear at least 3 rooms first.`; the action menu showed again in the Library with no battle |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc7.jpg` |

| Field | Details |
|---|---|
| Test case ID | TC-08 |
| Feature / area | Cleared rooms (Room.isCleared, Main.playGame) |
| Purpose | Revisiting a cleared room does not start another battle |
| Preconditions | Armory cleared; Monster.java finished |
| Test input / action | Leave the Armory, then move back into it |
| Expected result | Room description and action menu show; no battle |
| Actual result | Moved Library → Armory after clearing it: `--- Armory ---` and the action menu showed; no battle started |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc8.jpg` |

| Field | Details |
|---|---|
| Test case ID | TC-09 |
| Feature / area | Running (Battle.fight, Monster.resetHp, Main.playGame) |
| Purpose | Running sends the player back and the monster heals fully |
| Preconditions | In a battle outside the boss room; Monster.java finished |
| Test input / action | Attack once, choose `3. Run`, then re-enter the same room |
| Expected result | Player returns to the previous room; on re-entry the battle restarts with the monster at full HP |
| Actual result | Hit the Goblin down to 7 HP, chose `3`: printed `You run back the way you came.` and returned to the Entrance Hall. On re-entry, `A Goblin appears!` with `Goblin HP: 12` |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc9.png` |

| Field | Details |
|---|---|
| Test case ID | TC-10 |
| Feature / area | Play again (Main.main, Main.playGame) |
| Purpose | Play again resets the player, rooms, and cleared count |
| Preconditions | A game ended after clearing at least one room; Monster.java finished |
| Test input / action | Choose `1. Yes` at Play again?, Start, View Stats, then enter the Armory |
| Expected result | HP 40/40, attack 5, empty inventory; the Goblin battle starts again |
| Actual result | After Game Over, chose `1. Yes`: title menu showed. View Stats showed `HP: 40/40`, `Attack: 5`, all 3 slots `empty`; entering the Armory started the Goblin battle at `Goblin HP: 12` |
| Status | Pass |
| Screenshot filename | `screenshots/09-test-cases/tc10.jpg`, `screenshots/09-test-cases/tc10-reset.png` (empty inventory and Goblin restart) |

## Suggested test coverage
Choose cases that match the features actually implemented. Do not claim a feature has passed if it has not been tested.

- **Normal input:** a typical valid user entry.
- **Boundary input:** the smallest/largest or edge value relevant to the feature.
- **Invalid input:** an entry the program should reject or handle safely.
- **Decision paths:** test each meaningful branch or menu choice.
- **Repetition:** repeat an action and verify the loop behaves correctly.
- **Array behavior:** verify stored values and valid index access.
- **Completion:** verify the program reaches its intended ending or exit.

## Defect log

| ID | Problem observed | Steps to reproduce | Fix / action taken | Retest result |
|---|---|---|---|---|
| - | None observed during final playtest | - | - | - |

## Test summary
- Total test cases: 10
- Passed: 10 (TC-01 to TC-10)
- Failed: 0
- Pending: 0
- Known issues: None. `tc6-outside-battle.png` and `tc10-reset.png` are console output of the submitted code captured on 2026-12-05 outside IntelliJ; every other screenshot was taken in IntelliJ.
- Tested by: Consencino (TC-04 to TC-10 run as a scripted console playthrough with Claude Code)
- Test date: 2026-11-28 (TC-01 to TC-03), 2026-12-05 (TC-04 to TC-10)

Attach screenshots that clearly show the test input/action and the resulting output. Include enough context to identify what is being tested.
