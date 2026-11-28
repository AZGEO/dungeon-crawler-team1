# Team Contributions and Collaboration Record

## Purpose
The rubric evaluates whether all members contribute actively, collaborate effectively, and communicate professionally. Keep a truthful record of each member's work throughout the project.

## Team roster

| Member name | Agreed role / responsibility | Contact or communication method (optional) |
|---|---|---|
| [Consencino] | [Confirm: Part 1 (Player) or Part 4 (Main, InputHelper)] | [in-person/online] |
| [Labra] | [Confirm: Part 1 (Player) or Part 4 (Main, InputHelper)] | [in-person/online] |
| [Lopez] | Part 2: Room.java, World.java (owner named in file headers) | [in-person/online] |
| [Mamalias] | Part 3: Monster.java, Battle.java (owner named in Monster.java header) | [in-person/online] |

Parts follow docs/PROGRAM_DESIGN.md Section 5.

## Class status

| Class | Part | Status |
|---|---|---|
| Player.java | 1 | Complete |
| Room.java | 2 | Complete |
| World.java | 2 | Complete |
| Monster.java | 3 | **Pending teammate completion**: getHp, getAttack, takeDamage, isAlive, resetHp still throw TODO errors |
| Battle.java | 3 | Complete; checked against a stand-in Monster, needs a full playtest after Monster is done |
| Main.java | 4 | Complete |
| InputHelper.java | 4 | Complete |

## Contribution log

Member names are left to confirm where the git author is a handle (Azriel, AZGEO, e1jIn) and not a roster name.

| Date | Member | Task completed | Evidence / file affected | Status |
|---|---|---|---|---|
| 2026-11-05 | [Confirm: Azriel] | Wrote program design; removed Gold feature | docs/PROGRAM_DESIGN.md (472c66c) | Complete |
| 2026-11-06 | [Confirm: Azriel] | Created InputHelper with validated readInt / readText | src/InputHelper.java (7b4d6d4, 6f429df) | Complete |
| 2026-11-10 | [Confirm: Azriel] | Added skeleton files with TODO guides for Parts 1-3 | src/*.java (b20ceed) | Complete |
| 2026-11-10 | [Confirm: Azriel] | Player stats, inventory, useItem, showStats | src/Player.java (4445ddc, 86708ca) | Complete |
| 2026-11-15 | [Confirm: Azriel] | Main title menu, game loop, loot, play again | src/Main.java (0825cba, 26260d0) | Complete |
| 2026-11-26 | [Confirm: e1jIn] | Main.java comments and review | src/Main.java (96b258d) | Complete |
| 2026-11-28 | [Confirm: AZGEO] | Matched Main's battle result codes to Section 7 | src/Main.java (f0339ad) | Complete |
| 2026-11-28 | [Confirm: Lopez, committed by Azriel] | Built all 6 rooms, countCleared, chooseExit with boss lock | src/Room.java, src/World.java (bd21bdb) | Complete |
| 2026-11-28 | [Confirm: AZGEO] | Implemented Battle.fight (attack, use item, run, boss no-run) | src/Battle.java (54ef0ac) | Complete |
| - | [Mamalias] | Monster getters, takeDamage, isAlive, resetHp | src/Monster.java | **In progress** |

## Meeting and decision notes

| Date | Members present | Topics discussed | Decisions / next steps |
|---|---|---|---|
| [Date] | [Names] | [Topics] | [Agreed actions] |

## Collaboration checklist
- [ ] Responsibilities are discussed and understood by all members.
- [ ] Work is distributed fairly and recorded accurately.
- [ ] Members share progress and raise blockers early.
- [ ] Code changes are reviewed or tested by another member where practical.
- [ ] The team agrees on the final project version.
- [ ] Every member understands the submitted program well enough to explain their contribution.

Record actual contributions.
