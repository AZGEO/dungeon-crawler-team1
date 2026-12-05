# Team Contributions and Collaboration Record

## Purpose
The rubric evaluates whether all members contribute actively, collaborate effectively, and communicate professionally. Keep a truthful record of each member's work throughout the project.

## Team roster

| Member name | Agreed role / responsibility | Contact or communication method (optional) |
|---|---|---|
| Geoff Consencino | Battle.java, Main.java, InputHelper.java, docs/ files | Online (Messenger group chat & GitHub) |
| Eugene Jay Labra | Player.java | Online (Messenger group chat & GitHub) |
| Cynthric Lopez | Room.java, World.java | Online (Messenger group chat & GitHub) |
| Merry Claire Mamalias | Monster.java | Online (Messenger group chat & GitHub) |

## Class status

| Class | Owner | Status |
|---|---|---|
| Player.java | Labra | Complete |
| Room.java | Lopez | Complete |
| World.java | Lopez | Complete |
| Monster.java | Mamalias | Complete |
| Battle.java | Consencino | Complete; full playtest passed 2026-12-05 (TC-04 to TC-10) |
| Main.java | Consencino | Complete |
| InputHelper.java | Consencino | Complete |

## Contribution log

Members are credited by file owner. Several files were uploaded to GitHub by one account (Azriel), so the git author is not always the member who did the work.

| Date | Member | Task completed | Evidence / file affected | Status |
|---|---|---|---|---|
| 2026-11-05 | Consencino | Wrote program design; removed Gold feature | docs/PROGRAM_DESIGN.md (472c66c) | Complete |
| 2026-11-06 | Consencino | Created InputHelper with validated readInt / readText | src/InputHelper.java (7b4d6d4, 6f429df) | Complete |
| 2026-11-10 | Geoff Consencino (GitHub account Azriel) | Added skeleton files with TODO guides for Parts 1-3 | src/*.java (b20ceed) | Complete |
| 2026-11-10 | Eugene Jay Labra | Player stats, inventory, useItem, showStats | src/Player.java (4445ddc, 86708ca) | Complete |
| 2026-11-15 | Consencino | Main title menu, game loop, loot, play again | src/Main.java (0825cba, 26260d0) | Complete |
| 2026-11-26 | Eugene Jay Labra (GitHub account e1jIn) | Main.java comments and review | src/Main.java (96b258d) | Complete |
| 2026-11-28 | Consencino | Matched Main's battle result codes to Section 7 | src/Main.java (f0339ad) | Complete |
| 2026-11-28 | Cynthric Lopez | Built all 6 rooms, countCleared, chooseExit with boss lock | src/Room.java, src/World.java (bd21bdb) | Complete |
| 2026-11-28 | Consencino | Implemented Battle.fight (attack, use item, run, boss no-run) | src/Battle.java (54ef0ac) | Complete |
| 2026-11-30 | Merry Claire Mamalias | Monster getters, takeDamage, heal, isAlive, isDefeated, resetHp, displayInfo, attackPlayer | src/Monster.java (9912f19) | Complete |
| 2026-12-05 | Consencino | Full playtest TC-04 to TC-10; Battle prints final HP on defeat; removed Monster TODO guide comments | src/Battle.java, src/Monster.java, docs/TESTING_CHECKLIST.md | Complete |

## Meeting and decision notes

| Date | Members present | Topics discussed | Decisions / next steps |
|---|---|---|---|
| Early Nov 2026 (first project commits on 2026-11-03) | Geoff Consencino, Eugene Jay Labra, Cynthric Lopez, Merry Claire Mamalias | Project planning: game idea, features, class design, work split | Build a console dungeon crawler; split the code into Parts 1-4 (Player; Room and World; Monster and Battle; Main and InputHelper) |
| 2026-11-05 | Geoff Consencino, Eugene Jay Labra, Cynthric Lopez, Merry Claire Mamalias | Gold feature | Remove Gold, since it had no gameplay use; recorded in PROGRAM_DESIGN.md and PROJECT_REQUIREMENTS.md |
| 2026-12-05 | Geoff Consencino, Eugene Jay Labra, Cynthric Lopez, Merry Claire Mamalias | Final integration and testing | Merge Monster.java, run TC-01 to TC-10, add About / Credits, collect screenshots and PDFs, package the ZIP |

## Collaboration checklist
- [ ] Responsibilities are discussed and understood by all members.
- [ ] Work is distributed fairly and recorded accurately.
- [ ] Members share progress and raise blockers early.
- [ ] Code changes are reviewed or tested by another member where practical.
- [ ] The team agrees on the final project version.
- [ ] Every member understands the submitted program well enough to explain their contribution.

Record actual contributions.
