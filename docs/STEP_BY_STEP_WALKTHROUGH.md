# Step-by-Step Walkthrough

Dungeon Crawler, Team 1, IC-111 Programming Paradigm Final Project.
This guide follows the 11 demonstration steps in docs/SCREENSHOT_GUIDE.md, in order. The same content is in `screenshots/Team1_StepByStep_Walkthrough.pdf`. Test-case screenshots with captions are in `screenshots/Team1_TestCases.pdf`.

## Step 01: Project files

![Step 01: Project files](<../screenshots/01-project-folder.jpg>)

**What to do:**

1. Open the dungeon-crawler-team1 folder in IntelliJ IDEA (File > Open).
2. Expand the project tree to see the docs, screenshots, and src folders.

**What the screen shows:** The project tree shows docs/ with the project documents, screenshots/, and src/ with the 7 Java classes: Battle, InputHelper, Main, Monster, Player, Room, and World.

## Step 02: Java source folder

![Step 02: Java source folder](<../screenshots/02-java-source.jpg>)

**What to do:**

1. Expand the src folder.
2. Check that all 7 classes are present. Main is the class with the main method.

**What the screen shows:** The src folder holds Battle, InputHelper, Main, Monster, Player, Room, and World. Main shows the run icon because it contains main().

## Step 03: Opening and starting the program

![Step 03: Opening and starting the program](<../screenshots/03-program-start.png>)

**What to do:**

1. Double-click Main in src to open Main.java.
2. Click the green Run button at the top right (tooltip: Run 'Main.java'), or press Shift+F10.
3. Without an IDE: open a terminal in src, run javac *.java, then java Main.

**What the screen shows:** Main.java is open in IntelliJ with the title menu constants (START_GAME to QUIT_PROGRAM = 4) and the tooltip Run 'Main.java' (Shift+F10). The project tree on the left shows docs, screenshots, and the 7 classes in src. The game's output appears in the Run console after Run is clicked.

## Step 04: Initial screen

![Step 04: Initial screen](<../screenshots/04-initial-screen.jpg>)

**What to do:**

1. Wait for the title menu to appear in the Run console.
2. Type a menu number and press Enter.

**What the screen shows:** The first screen is the title menu: 1. Start, 2. How to Play, 3. About / Credits, 4. Quit. The game waits for a number.

## Step 05: Normal use: How to Play, About / Credits, and name entry

![Step 05: Normal use: How to Play, About / Credits, and name entry](<../screenshots/05-normal-use.jpg>)

**What to do:**

1. Type 2 to read How to Play. The title menu shows again.
2. Type 3 to read About / Credits. The title menu shows again.
3. Type 1 to start, then type your name and press Enter.

**What the screen shows:** How to Play lists the rules (40 HP, attack 5, 3 slots, Potion and Whetstone, boss lock, no running from the boss). About / Credits shows the course, instructor, and the 4 Team 1 members with their parts. Choosing 1 asks for a name and greets the player.

## Step 06: Feature demonstration: moving, battle, loot, and items

![Step 06: Feature demonstration: moving, battle, loot, and items](<../screenshots/06-features.jpg>)

**What to do:**

1. In the Entrance Hall choose 1. Move, then 1. Armory.
2. In the battle choose 1. Attack until the Goblin is defeated.
3. Choose 1. Take it to keep the Potion.
4. Choose 2. Use Item, then slot 1, to drink the Potion.

**What the screen shows:** Entering the Armory starts a battle with the Goblin (12 HP). Each attack does attack plus a random 0 to 2 damage, and the Goblin hits back for 3. After the win the room offers a Potion. Using it at 37/40 heals to 40/40, never above the maximum.

## Step 07: Decision example: the Boss Chamber lock

![Step 07: Decision example: the Boss Chamber lock](<../screenshots/07-decisions.jpg>)

**What to do:**

1. After clearing the Library, choose 1. Take it for the Potion.
2. Choose 1. Move, then 3. Boss Chamber.

**What the screen shows:** With fewer than 3 rooms cleared, the game prints 'Boss Chamber is locked. Clear at least 3 rooms first.' and the player stays in the same room.

## Step 08: Repeated interaction: returning to a cleared room

![Step 08: Repeated interaction: returning to a cleared room](<../screenshots/08-repeat-interactions.jpg>)

**What to do:**

1. From the Library choose 1. Move, then 1. Armory.

**What the screen shows:** The Armory was already cleared, so the room description and action menu show again with no new battle. The action menu repeats after every choice until the player quits or the game ends.

## Step 09: Test cases

![Step 09: Test cases](<../screenshots/09-test-cases/tc 1-2.jpg>)

**What to do:**

1. Run each test case in docs/TESTING_CHECKLIST.md by typing the listed inputs.
2. See screenshots/Team1_TestCases.pdf for every test-case screenshot with its caption.

**What the screen shows:** Example (TC-01 and TC-02): a blank line prints 'Please type a number.', 'abc' prints that it is not a whole number, and 5 prints 'Please choose a number from 1 to 4.' The menu asks again each time.

## Step 10: Completion: defeating the Dungeon Lord

![Step 10: Completion: defeating the Dungeon Lord](<../screenshots/10-game-completion.jpg>)

**What to do:**

1. Clear at least 3 rooms, then choose 1. Move and the Boss Chamber.
2. Choose 1. Attack (Run is not offered) and use Potions when HP is low.

**What the screen shows:** The last hit defeats the Dungeon Lord, the win banner '*** YOU WIN! The Dungeon Lord is defeated. ***' shows, and the game asks Play again? with 1. Yes and 2. No.

## Step 11: Final successful run and exit

![Step 11: Final successful run and exit](<../screenshots/11-final-run.png>)

**What to do:**

1. After the win, at Play again? type 2 (No) and press Enter.

**What the screen shows:** The final hit defeats the Dungeon Lord and the win banner shows. Choosing 2. No at Play again? prints 'Thanks for playing.' and the program ends with no error.

