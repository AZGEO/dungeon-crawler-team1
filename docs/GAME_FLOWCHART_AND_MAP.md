# Game Flowchart and Dungeon Map

Dungeon Crawler, Team 1, IC-111 Programming Paradigm Final Project.
This page shows how the program runs (flowchart) and how the dungeon is laid out (map). The same diagrams, drawn with standard shapes, are in `Team1_Flowchart_and_Map.pdf`.

## Flowchart symbols

| Symbol | Shape | Meaning | Mermaid syntax |
|---|---|---|---|
| Terminator | Oval | Start or end of the program | `([START])` |
| Input / Output | Parallelogram | Show text on screen, or read what the player types | `[/Input name/]` |
| Process | Rectangle | A calculation or a change to the game state | `[Mark room cleared]` |
| Decision | Diamond | A Yes / No question; the flow takes one branch | `{Choice = 4?}` |
| Predefined process | Rectangle with double sides | A step drawn in its own flowchart (the battle loop) | `[[Battle loop]]` |
| Connector | Circle | Jumps to the point with the same letter | `((R))` |

## 1. Main game flow

Every menu reads a whole line and asks again on letters, blank lines, or numbers out of range (`InputHelper.readInt`).

```mermaid
flowchart TD
    S([START]) --> M[/"Display title menu<br/>1 Start, 2 How to Play,<br/>3 About / Credits, 4 Quit"/]
    M --> C[/"Input menu choice (1-4)"/]
    C --> Q{"Choice = 4?"}
    Q -- Yes --> BYE[/"Print 'Goodbye.'"/] --> E1([END])
    Q -- No --> H{"Choice = 2 or 3?"}
    H -- Yes --> HT[/"Show How to Play<br/>or About / Credits"/] --> M
    H -- No --> N[/"Input player name"/]
    N --> P["Create Player: 40 HP, ATK 5, 3 empty slots<br/>Build 6 rooms; current = Entrance Hall"]
    P --> R[/"Show room name and description"/]
    R --> MON{"Uncleared monster<br/>in this room?"}
    MON -- Yes --> B[["Battle loop<br/>(see section 2)"]]
    B --> FL{"Player fled?"}
    FL -- Yes --> BACK["Monster HP back to full<br/>current = previous room"] --> R
    FL -- No --> LO{"Player lost?"}
    LO -- Yes --> GO["result = GAME OVER"] --> RES
    LO -- No --> CL["Mark room cleared"]
    CL --> LOOT[/"Offer loot: 1 Take / 2 Leave<br/>(full bag: loot is left behind)"/]
    LOOT --> WIN{"In Boss Chamber<br/>and room cleared?"}
    MON -- No --> WIN
    WIN -- Yes --> W["result = YOU WIN"] --> RES
    WIN -- No --> AM[/"Show action menu; input choice<br/>1 Move, 2 Use Item, 3 View Stats, 4 Quit"/]
    AM --> MV{"Choice = 1<br/>(Move)?"}
    MV -- Yes --> EX[/"Show exits; input exit number"/]
    EX --> LK{"Boss Chamber and<br/>fewer than 3 rooms cleared?"}
    LK -- Yes --> LKM[/"Print 'Boss Chamber is locked.<br/>Clear at least 3 rooms first.'"/] --> R
    LK -- No --> GOTO["previous = current<br/>current = chosen room"] --> R
    MV -- No --> UI{"Choice = 2<br/>(Use Item)?"}
    UI -- Yes --> USE[/"Show inventory; input slot (0 = cancel)<br/>Use the item, or print 'That slot is empty.'"/] --> R
    UI -- No --> ST{"Choice = 3<br/>(View Stats)?"}
    ST -- Yes --> STS[/"Show name, HP, ATK, inventory"/] --> R
    ST -- No --> QT["result = LEFT (Quit)"] --> RES
    RES[/"Print result: YOU WIN!, GAME OVER,<br/>or 'You step out of the dungeon.'<br/>Ask 'Play again?' and input 1 Yes / 2 No"/]
    RES --> PA{"Choice = 1<br/>(Yes)?"}
    PA -- Yes --> M
    PA -- No --> TH[/"Print 'Thanks for playing.'"/] --> E2([END])
```

### ASCII version

Circles such as `(R)` are connectors: the flow jumps to the matching circle.
Shapes: `( )` terminator, `/ /` input/output, `[ ]` process, `< >` decision, `[[ ]]` predefined process.

```
                ( START )
                    |
   (T) -----------> v
        / Display title menu:                     /
       /  1 Start 2 How to Play 3 Credits 4 Quit /
                    |
                    v
        / Input menu choice (1-4) /
                    |
                    v
           < Choice = 4? > ---Yes---> / Print 'Goodbye.' / ---> ( END )
                    | No
                    v
        < Choice = 2 or 3? > ---Yes---> / Show How to Play or Credits / ---> (T)
                    | No
                    v
         / Input player name /
                    |
                    v
   [ Create Player: 40 HP, ATK 5, 3 slots ]
   [ Build 6 rooms; current = Entrance Hall ]
                    |
   (R) -----------> v
     / Show room name and description /
                    |
                    v
   < Uncleared monster in this room? > ---No---> (A)
                    | Yes
                    v
       [[ Battle loop (section 2) ]]
                    |
                    v
            < Player fled? > ---Yes---> [ Monster HP back to full;   ] ---> (R)
                    | No                [ current = previous room    ]
                    v
            < Player lost? > ---Yes---> [ result = GAME OVER ] ---> (E)
                    | No
                    v
          [ Mark room cleared ]
                    |
                    v
   / Offer loot: 1 Take / 2 Leave        /
  /  (full bag: loot is left behind)    /
                    |
   (A) -----------> v
   < In Boss Chamber and room cleared? > ---Yes---> [ result = YOU WIN ] ---> (E)
                    | No
                    v
   / Action menu: 1 Move 2 Use Item 3 View Stats 4 Quit; input /
                    |
                    v
           < Choice = 1 (Move)? > ---Yes---> / Show exits; input exit /
                    | No                                 |
                    |                                    v
                    |               < Boss Chamber and fewer than 3 cleared? >
                    |                    | Yes                         | No
                    |                    v                             v
                    |   / Print 'Boss Chamber is locked.  /   [ previous = current;   ]
                    |  /  Clear at least 3 rooms first.' /    [ current = chosen room ]
                    |                    |                             |
                    |                    v                             v
                    |                   (R)                           (R)
                    v
        < Choice = 2 (Use Item)? > ---Yes---> / Show inventory; input slot;  / ---> (R)
                    | No                     /  use item or print 'empty'   /
                    v
       < Choice = 3 (View Stats)? > ---Yes---> / Show name, HP, ATK, items / ---> (R)
                    | No (4 = Quit)
                    v
            [ result = LEFT ]
                    |
   (E) -----------> v
   / Print result (YOU WIN! / GAME OVER / You step out...) /
  /  Ask 'Play again?' and input 1 Yes / 2 No             /
                    |
                    v
            < Choice = 1 (Yes)? > ---Yes---> (T)
                    | No
                    v
       / Print 'Thanks for playing.' / ---> ( END )
```

## 2. Battle loop (`Battle.fight`)

Run is offered only outside the Boss Chamber. Choosing an empty item slot costs no turn.

```mermaid
flowchart TD
    BS(["Battle starts:<br/>print 'A monster appears!'"]) --> LC{"Player alive AND<br/>monster alive?"}
    LC -- Yes --> SH[/"Show both HP values; menu<br/>1 Attack, 2 Use Item, 3 Run (not in Boss Chamber)<br/>Input choice"/]
    SH --> AT{"Choice = 1<br/>(Attack)?"}
    AT -- Yes --> DMG["damage = ATK + random 0 to 2<br/>monster HP -= damage (min 0)"] --> MT
    AT -- No --> IT{"Choice = 2<br/>(Use Item)?"}
    IT -- Yes --> SL[/"Show inventory; input slot (1-3)"/]
    SL --> EM{"Slot empty?"}
    EM -- Yes --> EMP[/"Print 'That slot is empty. Choose again.'"/] --> SH
    EM -- No --> APPLY["Apply item: Potion +15 HP (max 40)<br/>or Whetstone +2 ATK; slot becomes empty"] --> MT
    IT -- No --> RUN["Choice 3 (Run): monster HP back to full<br/>print 'You run back the way you came.'"] --> RF(["Return FLED"])
    MT{"Monster alive?"}
    MT -- Yes --> HIT["Monster attacks:<br/>player HP -= monster ATK (min 0)"] --> LC
    MT -- No --> LC
    LC -- No --> PAL{"Player alive?"}
    PAL -- Yes --> WON[/"Print 'You defeated the monster!'"/] --> RW(["Return WON"])
    PAL -- No --> LOST[/"Print 'You were defeated by the monster.'<br/>and 'Final HP: 0/40'"/] --> RL(["Return LOST"])
```

### ASCII version

```
   ( Battle starts: print 'A <monster> appears!' )
                        |
   (L) ---------------> v
       < Player alive AND monster alive? > ---No---> (X)
                        | Yes
   (M) ---------------> v
   / Show both HP values; menu 1 Attack 2 Use Item 3 Run /
  /  (Run hidden in Boss Chamber); input choice          /
                        |
                        v
            < Choice = 1 (Attack)? > ---Yes---> [ damage = ATK + random 0-2   ] ---> (K)
                        | No                    [ monster HP -= damage (min 0) ]
                        v
           < Choice = 2 (Use Item)? > ---Yes---> / Show inventory; input slot /
                        | No                                  |
                        v                                     v
   [ Choice 3 (Run): monster HP back to full; ]       < Slot empty? > ---Yes---> / Print 'That slot is /
   [ print 'You run back the way you came.'   ]               | No              /  empty.' (no turn)  / ---> (M)
                        |                                     v
                        v                   [ Apply Potion (+15 HP, max 40) or Whetstone (+2 ATK) ] ---> (K)
                ( Return FLED )

   (K) ---------------> v
               < Monster alive? > ---No---> (L)
                        | Yes
                        v
   [ Monster attacks: player HP -= monster ATK (min 0) ] ---> (L)

   (X) ---------------> v
               < Player alive? > ---No---> / Print 'You were defeated by the <monster>.' / ---> ( Return LOST )
                        | Yes             /  and 'Final HP: 0/40'                       /
                        v
   / Print 'You defeated the <monster>!' / ---> ( Return WON )
```

## 3. Dungeon map

All exits work both ways. The Boss Chamber stays locked until at least 3 rooms are cleared (`World.ROOMS_TO_UNLOCK = 3`), and the boss cannot be escaped.

```mermaid
flowchart BT
    R0["0 Entrance Hall<br/>START, no monster"]
    R1["1 Armory<br/>Goblin HP 12 / ATK 3<br/>Loot: Potion"]
    R2["2 Crypt<br/>Skeleton HP 15 / ATK 4<br/>Loot: Whetstone"]
    R3["3 Library<br/>Bat HP 10 / ATK 5<br/>Loot: Potion"]
    R4["4 Cellar<br/>Ghoul HP 20 / ATK 5<br/>Loot: Potion"]
    R5["5 Boss Chamber<br/>Dungeon Lord HP 35 / ATK 6<br/>No loot; no Run"]
    R0 --- R1
    R0 --- R2
    R1 --- R3
    R2 --- R4
    R3 --- R4
    R3 -. locked until 3 cleared .- R5
    R4 -. locked until 3 cleared .- R5
```

### ASCII version

```
                    +---------------------------+
                    |      5  BOSS CHAMBER      |
                    | Dungeon Lord  HP 35 ATK 6 |
                    |  No loot, Run not allowed |
                    +---------------------------+
                      #                       #
       LOCKED until   #                       #   LOCKED until
       3 rooms cleared#                       #   3 rooms cleared
                      #                       #
      +----------------------+       +----------------------+
      |      3  LIBRARY      |-------|      4  CELLAR       |
      |  Bat    HP 10  ATK 5 |       |  Ghoul  HP 20  ATK 5 |
      |  Loot: Potion        |       |  Loot: Potion        |
      +----------------------+       +----------------------+
                 |                              |
      +----------------------+       +----------------------+
      |      1  ARMORY       |       |      2  CRYPT        |
      |  Goblin HP 12  ATK 3 |       | Skeleton HP 15 ATK 4 |
      |  Loot: Potion        |       |  Loot: Whetstone     |
      +----------------------+       +----------------------+
                         \               /
                    +---------------------------+
                    |    0  ENTRANCE HALL       |
                    |  START here, no monster   |
                    +---------------------------+

   ---  open path (both ways)      ###  path to the Boss Chamber (locked until 3 cleared)
```

## 4. Room quick reference

| # | Room | Monster | HP | ATK | Loot after the win | Exits |
|---|---|---|---|---|---|---|
| 0 | Entrance Hall (start) | None | - | - | - | 1 Armory, 2 Crypt |
| 1 | Armory | Goblin | 12 | 3 | Potion | 0 Entrance Hall, 3 Library |
| 2 | Crypt | Skeleton | 15 | 4 | Whetstone | 0 Entrance Hall, 4 Cellar |
| 3 | Library | Bat | 10 | 5 | Potion | 1 Armory, 4 Cellar, 5 Boss Chamber |
| 4 | Cellar | Ghoul | 20 | 5 | Potion | 2 Crypt, 3 Library, 5 Boss Chamber |
| 5 | Boss Chamber | Dungeon Lord | 35 | 6 | None (beating it wins the game) | 3 Library, 4 Cellar |

**Rules to remember**
- The player starts with 40 HP, ATK 5, and 3 empty inventory slots.
- Player damage = ATK + a random 0 to 2. A monster always hits for its ATK.
- Potion: +15 HP, never above 40. Whetstone: +2 ATK. An item works only when it is used.
- Boss Chamber unlock rule: at least 3 rooms must be cleared. Before that, choosing it prints `Boss Chamber is locked. Clear at least 3 rooms first.` and the player stays put.
- Running away returns the player to the previous room and heals the monster to full. The boss cannot be escaped.
- A cleared room stays cleared, so going back into it starts no battle.

Source: `src/World.java` (rooms, exits, loot), `src/Monster.java` (HP and ATK arrays), `src/Main.java` (game flow), `src/Battle.java` (battle loop).
