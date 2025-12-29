import java.util.Scanner;
import java.util.Random;

public class PF_Project {
    static Scanner inp = new Scanner(System.in);
    static Random rand = new Random();
    static int score = 0;
    public static void main(String [] args){
        int end = 1;
        int exit = 1;
        do{
        System.out.println("================");
        System.out.println("   PF Project");
        System.out.println("================");
        System.out.println("  Game Archive");
        System.out.println("................");
        System.out.println("Choose Game");
        System.out.print("  1. Treasure Hunt" + "\n  2. Tic Tac Toe" + "\n  3. Guess The Number" + "\n  Choose 0 To Exit The Menu");
        System.out.print("\n  Choice (1-3):"); int choice = inp.nextInt();
        switch(choice){
            case 1:
            exit = 1;
            do{
        showWelcome();
        playGame();
        System.out.println("Enter 1 To Play Again And 0 To Exit To Main Menu:");
        exit = inp.nextInt();
            }while (exit != 0);
        System.out.println("Thank you for playing CHEST QUEST!");
        System.out.println("****************************************");
        continue;
            case 2:
            exit = 1;
            do{
        System.out.println("         ===================");
        System.out.println("          ---Tic Tac Toe---");
        System.out.println("         ===================");
        System.out.println("---------------------------------------");
        game();
        System.out.println("Enter 1 To Play Again And 0 To Exit To Main Menu:");
        exit = inp.nextInt();
            }while (exit != 0);
        System.out.println("Thank you for playing TIC TAC TOE");
        System.out.println("----------------------------------------");
        continue;
            case 3:
            exit = 1;
            do{
        System.out.println("................. WELCOME TO NUMBERMINDS....................");
        System.out.println("...............Can you beat the computer's number?..........");
        System.out.println("............................................................");

        startGame(); //calling method so it used in main 
        System.out.println("Enter 1 To Play Again And 0 To Exit To Main Menu:");
        exit = inp.nextInt();
            }while (exit != 0);
        System.out.println("Thank you for playing NUMBERMINDS");
        System.out.println("......................................");
        continue;
            case 0:
            end = 0;
            break;
        }

        }while(end != 0);
    System.out.println("  ==============================================================");
    System.out.println("               Thanks For Playing Our Games");
    System.out.println("  ==============================================================");
    System.out.println("  Treasure Humt Developed By: Syeda Sehrish Fatima (FA25-BCS-101)");
    System.out.println("  ==============================================================");
    System.out.println("  Tic Tac Toe Developed By: Muhammad Uzair (FA25-BCS-087)");
    System.out.println("  ==============================================================");
    System.out.println("  Number Minds Developed By: Sahab Fatima (FA25-BCS-94)");
    System.out.println("  ==============================================================");
    }
    //Welcome screen for Treasure Hunt
    public static void showWelcome() {
        System.out.println("       ****************************************");
        System.out.println("       *                                      *");
        System.out.println("       *          CHEST QUEST                 *");
        System.out.println("       *      Hunt For The Hidden Gold!       *");
        System.out.println("       *                                      *");
        System.out.println("       ****************************************");
        System.out.println();
        System.out.println("  Welcome, brave adventurer!");
        System.out.println("  Your mission: find the hidden treasure buried on the island!");
        System.out.println("  You have limited moves - choose wisely!");
        System.out.println("  -----------------------------------------------------------");
    }
    //choosing difficulty
    public static int chooseDifficulty(Scanner scanner) {
        System.out.println("  Choose difficulty level:");
        System.out.println("  1. Easy   (3x3 island, 6 attempts)");
        System.out.println("  2. Medium (5x5 island, 5 attempts)");
        System.out.println("  3. Hard   (7x7 island, 4 attempts)");
        System.out.print("  Enter your choice: ");
        int playerChoice = scanner.nextInt();

        // Giving SOP for which level user will choose
        if (playerChoice == 1) {
            System.out.println("\n  You chose EASY \n  That's been one of my mantras - focus and simplicity. Simple can be harder than complex\n");
            return 3;
        } else if (playerChoice == 2) {
            System.out.println("\n  You chose MEDIUM \n  The harder the conflict, the greater the triumph\\n" + //
                                "");
            return 5;
        } else if (playerChoice == 3) {
            System.out.println("\n  You chose HARD — only true pirates dare!\n  The harder the conflict, the greater the triumph\\n" + //
                                "");
            return 7;
        } else {
            System.out.println("\n  Invalid choice! We are giving you medium level, to test your skilla.\n");
            return 5; // fallback to medium
        }
    }
  //Draw the island map that will be using a * sign, full map will be of * sign and when we need to locate current location of player X will be shown
    // We are not using String [] args in drawMap() because it is a custom method not main method, we are calling custom method to use get data for variable we only use for making map
    public static void drawMap(int mapSize, int playerRow, int playerCol) {
        System.out.println();
        System.out.println("  MAP OF THE ISLAND (" + mapSize + "x" + mapSize + ")");
        
        // Printing column headers
        System.out.print("    ");
        for (int col = 1; col <= mapSize; col++) {
            System.out.print(col + "   ");
        }
        System.out.println();
        
        // Printing the actual map
        for (int row = 1; row <= mapSize; row++) {
            System.out.print(row + " | ");
            for (int col = 1; col <= mapSize; col++) {
                if (row == playerRow && col == playerCol) {
                    System.out.print("X   "); // The X sign shows that the player is here
                } else {
                    System.out.print("*   "); // when we only get * sign it shows that it is an unexplored territory
                }
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------");
    }

    // Giving hints to help the player in finging the treasure. In this we also used custom method
    public static void giveHint(int treasureR, int treasureC, int guessR, int guessC) {
        
        if (guessR < treasureR) {
            System.out.println("  ------------------------------");
            System.out.println("  The Treasure Is Further SOUTH.");
            System.out.println("  ------------------------------");
        } else if (guessR > treasureR) {
            System.out.println("  ------------------------------");
            System.out.println("  The Treasure Is Further NORTH.");
            System.out.println("  ------------------------------");
        }

        if (guessC < treasureC) {
            System.out.println("  -----------------------------");
            System.out.println("  The Treasure Is Further EAST.");
            System.out.println("  -----------------------------");
        } else if (guessC > treasureC) {
            System.out.println("  -----------------------------");
            System.out.println("  The Treasure Is Further WEST.");
            System.out.println("  -----------------------------");
        }
    }

    // Random motivational messages to make it interesting, here we use random motivation so we don't get same message every time. 
    public static void randomMotivation() {
        double randomNum = Math.random();
        int messageType = (int) (randomNum * 4) + 1;
        
        switch (messageType) {
            case 1:
                System.out.println("  'Fortune Favors The Bold' Keep Searching.");
                System.out.println("  =========================================");
                break;
            case 2:
                System.out.println("  Not All Those Who Wander Are Lost.");
                System.out.println("  ==================================");
                break;
            case 3:
                System.out.println("  Adventure Is Worthwhile In Itself");
                System.out.println("  =================================");
                break;
            case 4:
                System.out.println("  A Smooth Sea Never Made A Skilled Sailor");
                System.out.println("  ========================================");
                break;
            default:
                // This shouldn't happen but just in case hehehehe..........
                System.out.println("  Keep Going, Adventurer!");
        }
    }
        // Now we are finding if person is close to locaion or not, in these steps we are suing Math.abs to convert - sign to +    
        public static void proximityHint(int treasureRow, int treasureCol, int guessRow, int guessCol) {
        int rowDiff = Math.abs(treasureRow - guessRow);
            int colDiff = Math.abs(treasureCol - guessCol);
            int totalDiff = rowDiff + colDiff;

            if (totalDiff == 1) {
            System.out.println("  You Are Too Close");
            System.out.println("  -----------------");
            } else if (totalDiff == 2) {
            System.out.println("  You Are On The Right Path");
            System.out.println("  -------------------------");
            } else if (totalDiff <= 4) {
            System.out.println("  You Should Move Ahead, You Are Going To Win This");
            System.out.println("  ------------------------------------------------");
            } else {
            System.out.println("  Nah You Are Going Wrong Way, Change Your Path Bro");
            System.out.println("  -------------------------------------------------");
            }

    }

    // Victory,if any of you can change and make it better then please do, it is eating my brain
    public static void drawTreasureBox() {
        System.out.println();
        System.out.println("           *************************");
        System.out.println("           *    YOU FOUND THE      *");
        System.out.println("           *      TREASURE!        *");
        System.out.println("           *   ________________    *");
        System.out.println("           *  |  $$$  $$$  $$$ |   *");
        System.out.println("           *  |  $$$  $$$  $$$ |   *");
        System.out.println("           *  |________________|   *");
        System.out.println("           *************************");
        System.out.println();
    }

    // Game over screen 
    public static void drawLoserSign() {
        System.out.println();
        System.out.println("       *******************************");
        System.out.println("       *          GAME  OVER         *");
        System.out.println("       *        You Lost The         *");
        System.out.println("       *            Treasure         *");
        System.out.println("       *******************************");
        System.out.println();
    }

    // Main game loop
    public static void playGame() {
        Scanner input = new Scanner(System.in);
        int gridSize = chooseDifficulty(input);
        
        // Set attempts based on difficulty
        int remainingAttempts;
        if (gridSize == 3) {
            remainingAttempts = 6;
        } else if (gridSize == 5) {
            remainingAttempts = 5;
        } else {
            remainingAttempts = 4;
        }

        // Generate random treasure location- we are calling math.random method to place treasure at random places everytime
        int treasureRow = (int) (Math.random() * gridSize) + 1;
        int treasureCol = (int) (Math.random() * gridSize) + 1;

        // Player starts will be (1,1)
        int playerRow = 1;
        int playerCol = 1;

        System.out.println("  The Island Is " + gridSize + "x" + gridSize + ".");
        System.out.println("  Enter Coordinates In Row And Column (Both 1 To " + gridSize + ").");
        System.out.println("-----------------------------------------------------");

        // Here we are again using custom method
        drawMap(gridSize, playerRow, playerCol);

        while (remainingAttempts > 0) {
            System.out.println("  Attempts Left: " + remainingAttempts);
            System.out.print("  Enter Row: ");
            int guessRow = input.nextInt();
            System.out.print("  Enter Column: ");
            int guessCol = input.nextInt();

            // Here we are checking if person is doing invalid attempts. If any of if conditions are true we will get a message invalid corrdinates
            if (guessRow < 1 || guessRow > gridSize || guessCol < 1 || guessCol > gridSize) {
                System.out.println("  Invalid Coordinates. Please Enter Values Between 1 And " + gridSize + ".");
                System.out.println();
                continue; // try again without losing an attempt
            }

            // Updating player position (Again we have custom method)
            playerRow = guessRow;
            playerCol = guessCol;
            drawMap(gridSize, playerRow, playerCol);

            // Check if they found it!
            if (guessRow == treasureRow && guessCol == treasureCol) {
                System.out.println("  CONGRATULATIONS! You Found The Treasure!");
                drawTreasureBox();
                
                return; // exit
            
                                   
            } else {
                System.out.println("  ==============================");
                System.out.println("  That Is Not The Treasure Spot.");
                giveHint(treasureRow, treasureCol, guessRow, guessCol);
                proximityHint(treasureRow, treasureCol, guessRow, guessCol);
                remainingAttempts = remainingAttempts - 1; 
                
                if (remainingAttempts > 0) {
                    randomMotivation();
                    System.out.println();
                }
            }
        }

        // These steps will show that player is out of attempts
        System.out.println("You Ran Out Of Lives!");
        System.out.println("The Treasure Was At Row " + treasureRow + ", Column " + treasureCol + ".");
        drawLoserSign();
    }
  public static void grid(String s1,String s2,String s3,String s4,String s5,String s6,String s7,String s8,String s9)// Draws a grid 3x3 for tictactoe
    {
        System.out.print("              " + s1 + " | "); System.out.print(s2 + " | "); System.out.println(s3);
        System.out.println("             ---+---+---");
        System.out.print("              " + s4 + " | "); System.out.print(s5 + " | "); System.out.println(s6);
        System.out.println("             ---+---+---");
        System.out.print("              " + s7 + " | "); System.out.print(s8 + " | "); System.out.println(s9);
    }
    public static void game()// method for main logic of the tictactoe game
    {
        String s1 = " ", s2 = " ", s3 = " ", s4 = " ", s5 = " ", s6 = " ", s7 = " ", s8 = " ", s9 = " ";
        
        String currentPlayer = "O";
        System.out.println("  Choose Player Number (1: X, 2: O):"); // chooses symbol for the player
        int playerNumber = inp.nextInt();
        System.out.println("---------------------------------------");
        int count = 0;
        int prevcount = 0;
        int result = 0;
        if(playerNumber == 1) //for setting the current player
        {
            currentPlayer = "X";
        }
        else{
            currentPlayer = "O";
        }

        System.out.println("  Slot Numbers:");
        System.out.print("              " + 1 + " | "); System.out.print(2 + " | "); System.out.println(3);
        System.out.println("             ---+---+---");
        System.out.print("              " + 4 + " | "); System.out.print(5 + " | "); System.out.println(6);
        System.out.println("             ---+---+---");
        System.out.print("              " + 7 + " | "); System.out.print(8 + " | "); System.out.println(9);
        System.out.println("");
        System.out.println("---------------------------------------");
        System.out.println("");

        do{
            grid(s1, s2, s3, s4, s5, s6, s7, s8, s9);
            System.out.println("---------------------------------------");

            if(count != prevcount){//in case the invalid input messes up the order i.e. so that player 'X' doesnt get two consecutive turns when "O" inputs an invalid slot
                if(currentPlayer.equals("O")){
                    currentPlayer = "X";
                    playerNumber = 1;
                }
                else{
                    currentPlayer = "O";
                    playerNumber = 2;
                }
            }
            System.out.print("  Enter Slot Number (1-9): ");int playerChoice = inp.nextInt(); //input choice of slot from the current player
            if(playerChoice == 1 && s1.equals(" ")){
                s1 = currentPlayer;
            }
            else if(playerChoice == 2 && s2.equals(" ")){
                s2 = currentPlayer;
            }
            else if(playerChoice == 3 && s3.equals(" ")){
                s3 = currentPlayer;
            }
            else if(playerChoice == 4 && s4.equals(" ")){
                s4 = currentPlayer;
            }
            else if(playerChoice == 5 && s5.equals(" ")){
                s5 = currentPlayer;
            }
            else if(playerChoice == 6 && s6.equals(" ")){
                s6 = currentPlayer;
            }
            else if(playerChoice == 7 && s7.equals(" ")){
                s7 = currentPlayer;
            }
            else if(playerChoice == 8 && s8.equals(" ")){
                s8 = currentPlayer;
            }
            else if(playerChoice == 9 && s9.equals(" ")){
                s9 = currentPlayer;
            }
            else{
                prevcount = count; //refer to the if statement at the start of the method
                System.out.println("---------------------------------------");
                System.out.println("  Invalid Input Or Slot Already Taken");
                System.out.println("---------------------------------------");
                continue;
            }
        System.out.println("---------------------------------------");
            if((s1.equals(s2) && s2.equals(s3) && !s1.equals(" ")) || 
            (s4.equals(s5) && s5.equals(s6) && !s4.equals(" ")) || 
            (s7.equals(s8) && s8.equals(s9) && !s7.equals(" ")) || 
            (s1.equals(s4) && s4.equals(s7) && !s1.equals(" ")) || 
            (s2.equals(s5) && s5.equals(s8) && !s2.equals(" ")) || 
            (s3.equals(s6) && s6.equals(s9) && !s3.equals(" ")) || 
            (s1.equals(s5) && s5.equals(s9) && !s1.equals(" ")) || 
            (s3.equals(s5) && s5.equals(s7) && !s3.equals(" "))){//checking for a win
        result = 1; //ending condition for the do-while loop
        break;
        }
        count++;// to keep track of moves 
        if(count == 9){//breaking loop once all valid choices have been made i.e. in case of a draw
            break;
        }   
    }while(result != 1);

    grid(s1, s2, s3, s4, s5, s6, s7, s8, s9); // for the final state of the grid 
    System.out.println("  ---------------------------------------");
    if(result == 1){
        System.out.println("  Player-" + playerNumber + "(" + currentPlayer + ")" + " Wins The Game");
    }
    else{
        System.out.println("  Game Is A Draw");
    }
    System.out.println("  ---------------------------------------");
    
    }
    // start the game and display menu 
    static void startGame() //method defined
    {  
        boolean playAgain = true;

        while (playAgain) // loop for replay
        { 
            System.out.println("\n  Choose Difficulty Level:"); 
            System.out.println("  1. Easy (1-10)");
            System.out.println("  2. Medium (1-50)");
            System.out.println("  3. Hard (1-100)");
            System.out.print("  Enter Your Choice: ");
            int level = inp.nextInt();

            int maxNumber = 0;

            // using SWITCH to set difficulty
            switch (level) {
                case 1:
                    maxNumber = 10;
                    break;
                case 2:
                    maxNumber = 50;
                    break;
                case 3:
                    maxNumber = 100;
                    break;
                default:
                    System.out.println("  Invalid choice! Defaulting to Easy mode.");
                    maxNumber = 10;
            }

            playRound(maxNumber); // call method (it would be used in main)

            System.out.print("  Do You Want To Continue Playing? (yes/no): ");
            String again = inp.next().toLowerCase();
            if (!again.equals("yes")) {
                playAgain = false;
            }
        }

        showSummary(); // final method call
    }

    // one game round
    static void playRound(int maxNumber) {
        int secret = rand.nextInt(maxNumber) + 1;
        int attempts = 0;
        boolean found = false;

        System.out.println("\n  I'm Thinking Of A Number Between 1 And " + maxNumber + ".");
        System.out.println("  Try To Guess It!");

        while (!found) // loop until correct guess
        { 
            System.out.print("  Enter Your Guess: ");
            int guess = inp.nextInt();
            attempts++;

            // call another method to check guess
            found = checkGuess(secret, guess, attempts);
        }
    }

    // check if guess is correct (if-else example)
    static boolean checkGuess(int secret, int guess, int tries) {
        if (guess == secret) {
            System.out.println("  Correct! You found the number in " + tries + " tries!");
            score += (100 - (tries * 10)); // fewer tries = more points
            return true;
        } else if (guess < secret) {
            System.out.println("  !! Too low! Try again.");
        } else {
            System.out.println("  !! Too high! Try again.");
        }

        return false;
    }

    // show summary (method...)
    static void showSummary() {
        System.out.println("  ..................GAME OVER............ ");
        System.out.println("  Your Total Score: " + score);
    }

}
