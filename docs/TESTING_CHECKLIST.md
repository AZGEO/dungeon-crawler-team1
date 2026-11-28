# Testing Plan and Test-Case Record

## Purpose
Test the completed Java program before submission. The instructor's instructions require screenshots of test cases, collected into one PDF or included in the ZIP folder.

## General testing checklist
- [ ] Program launches successfully.
- [ ] Main screen or starting interaction appears correctly.
- [ ] Each implemented feature is tested.
- [ ] Expected user inputs produce expected results.
- [ ] Invalid inputs are handled appropriately.
- [ ] Each important selection/decision path is tested.
- [ ] Repetition and exit behavior are tested.
- [ ] Array-related behavior is tested.
- [ ] Program can complete a normal run without crashing.
- [ ] Program can be restarted and tested again.

## Test-case template

Create one entry for each meaningful test.

Cases TC-01 to TC-10 come from docs/PROGRAM_DESIGN.md Section 9. Any case that needs a battle stays **Pending** until Monster.java is finished: on 2026-11-28, entering any monster room crashed with `UnsupportedOperationException` at `Monster.isAlive`. The cases marked Pass were run in the console on 2026-11-28 by piping the inputs into `java Main`. Screenshots still need to be captured.

| Field | Details |
|---|---|
| Test case ID | TC-01 |
| Feature / area | Input validation (InputHelper.readInt) |
| Purpose | Letters and symbols are rejected at a menu |
| Preconditions | Title menu is showing |
| Test input / action | Enter `abc`, then `#!`, then `2` |
| Expected result | Each bad entry prints an error and asks again; `2` opens How to Play |
| Actual result | Printed `"abc" is not a whole number. Try again.` and `"#!" is not a whole number. Try again.`, then showed How to Play |
| Status | Pass |
| Screenshot filename | `05-test-tc01.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-02 |
| Feature / area | Input validation (InputHelper.readInt) |
| Purpose | Blank lines and out-of-range numbers are rejected |
| Preconditions | Title menu is showing |
| Test input / action | Enter a blank line, then `9`, then `0`, then `1` |
| Expected result | Blank asks for a number; 9 and 0 ask for 1 to 3; `1` starts the game |
| Actual result | Printed `Please type a number.`, then `Please choose a number from 1 to 3.` twice, then asked for the name |
| Status | Pass |
| Screenshot filename | `06-test-tc02.png` (to capture) |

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
| Screenshot filename | `07-test-tc03.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-04 |
| Feature / area | HP limits (Player.takeDamage, Player.heal) |
| Purpose | HP never drops below 0 and a Potion never heals above 40 |
| Preconditions | Player holds a Potion; Monster.java finished |
| Test input / action | Use a Potion at 35/40 HP; then lose a battle |
| Expected result | HP shows 40/40 after the Potion; HP shows 0 at Game Over, never negative |
| Actual result | Not run yet |
| Status | Pending |
| Screenshot filename | `08-test-tc04.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-05 |
| Feature / area | Inventory full (Main.offerLoot, Player.addItem) |
| Purpose | Loot is refused safely when all 3 slots are used |
| Preconditions | 3 items already held; Monster.java finished |
| Test input / action | Clear a fourth room and choose `1. Take it` |
| Expected result | Prints `Your bag is full, so you leave the ... behind.`; inventory unchanged |
| Actual result | Not run yet |
| Status | Pending |
| Screenshot filename | `09-test-tc05.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-06 |
| Feature / area | Empty slot (Player.useItem, Main.useItemOutOfBattle, Battle.fight) |
| Purpose | Using an empty slot does nothing and costs no battle turn |
| Preconditions | Inventory empty |
| Test input / action | Outside battle: action menu `2`, slot `1`. In battle: `2`, slot `1` |
| Expected result | Prints that the slot is empty; in battle the monster does not attack and the menu shows again |
| Actual result | Outside battle: printed `That slot is empty.` and went back to the room. In battle: not run yet |
| Status | Pending (outside-battle part passed 2026-11-28) |
| Screenshot filename | `10-test-tc06.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-07 |
| Feature / area | Boss lock (World.chooseExit) |
| Purpose | The Boss Chamber cannot be entered before 3 rooms are cleared |
| Preconditions | Player in Library or Cellar with fewer than 3 rooms cleared; Monster.java finished |
| Test input / action | Move, then choose Boss Chamber |
| Expected result | Prints `Boss Chamber is locked. Clear at least 3 rooms first.`; player stays in the same room |
| Actual result | Not run yet |
| Status | Pending |
| Screenshot filename | `11-test-tc07.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-08 |
| Feature / area | Cleared rooms (Room.isCleared, Main.playGame) |
| Purpose | Revisiting a cleared room does not start another battle |
| Preconditions | Armory cleared; Monster.java finished |
| Test input / action | Leave the Armory, then move back into it |
| Expected result | Room description and action menu show; no battle |
| Actual result | Not run yet |
| Status | Pending |
| Screenshot filename | `12-test-tc08.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-09 |
| Feature / area | Running (Battle.fight, Monster.resetHp, Main.playGame) |
| Purpose | Running sends the player back and the monster heals fully |
| Preconditions | In a battle outside the boss room; Monster.java finished |
| Test input / action | Attack once, choose `3. Run`, then re-enter the same room |
| Expected result | Player returns to the previous room; on re-entry the battle restarts with the monster at full HP |
| Actual result | Not run yet |
| Status | Pending |
| Screenshot filename | `13-test-tc09.png` (to capture) |

| Field | Details |
|---|---|
| Test case ID | TC-10 |
| Feature / area | Play again (Main.main, Main.playGame) |
| Purpose | Play again resets the player, rooms, and cleared count |
| Preconditions | A game ended after clearing at least one room; Monster.java finished |
| Test input / action | Choose `1. Yes` at Play again?, Start, View Stats, then enter the Armory |
| Expected result | HP 40/40, attack 5, empty inventory; the Goblin battle starts again |
| Actual result | Not run yet (Play again → title menu worked on 2026-11-28, but the reset can't be checked without a battle) |
| Status | Pending |
| Screenshot filename | `14-test-tc10.png` (to capture) |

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
| BUG-01 | [Complete] | [Complete] | [Complete] | [Pass / Fail] |

## Test summary
- Total test cases: 10
- Passed: 3 (TC-01, TC-02, TC-03)
- Failed: 0
- Pending: 7 (TC-04 to TC-10, waiting on Monster.java)
- Known issues: Every battle crashes until Monster.java's getHp, getAttack, takeDamage, isAlive, and resetHp are finished.
- Tested by: [Names]
- Test date: [Date]

Attach screenshots that clearly show the test input/action and the resulting output. Include enough context to identify what is being tested.
