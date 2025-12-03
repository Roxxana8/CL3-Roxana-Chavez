import java.io.File;
import java.util.Scanner;
import java.util.Random;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class Game {
	// TODO: Attributes
	File file;
    int numCharacters;
    Character[] characters;
    Character playerOne;
    Character playerTwo;

	// Default Constructor - DO NOT MODIFY
	public Game() {};

	// TODO: Implement setupGame() - DO NOT MODIFY METHOD HEADER
	public void setupGame() {
        Scanner input = new Scanner(System.in);
        int selection = 0;

        System.out.println("Which universe would you like to battle in?"); //selectio of universe
        System.out.println("1. Pokemon");
        System.out.println("2. Star Wars");
        System.out.println("3. Marvel");
        System.out.println("4. DC");
        System.out.println(); //blank


        while (selection < 1 || selection > 4) {
            System.out.print("Enter your choice (1–4): ");
            if (input.hasNextInt()) {
                selection = input.nextInt();
            } else {
                input.next();
            }
        }//while

        String filename = "";
        if (selection == 1) {
            filename = "pokemon.txt";
        } else if (selection == 2) {
            filename = "starwars.txt";          //file options
        } else if (selection == 3) {
            filename = "marvel.txt";
        } else {
            filename = "dc.txt";
        }


		// These three lines must be included in this method as the last lines. DO NOT DELETE THEM. IF YOU CHOOSE TO CONSOLIDATE THEM INTO A SINGLE METHOD, MODIFY AS NEEDED.
		this.file = new File(filename); // replace TODO with the correct filename based on the user's selection
	    this.countCharactersInFile(); 
	    this.readCharacters();	
	} //set up game

	/** TODO: Implement countCharactersInFile() - DO NOT MODIFY METHOD HEADER
  	 ** ALTERNATIVELY, YOU CAN CONSOLIDATE BOTH readCharacters() and countCharactersInFile() methods into a single method. You may also choose
  	 ** to use a LinkedList instead of an array. This modification is optional. If you choose to do this, then you may modify the method header
  	 ** as needed. 
  	**/
	private void countCharactersInFile() {
		int count = 0;
        try {
            Scanner reader = new Scanner(this.file);
            while (reader.hasNextLine()) {
                reader.nextLine();                          //copies form cl2 file not found
                count++;
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        this.numCharacters = count;
	} //countCharactersInFile

	/** TODO: Implement readCharacters() - DO NOT MODIFY METHOD HEADER
  	 ** ALTERNATIVELY, YOU CAN CONSOLIDATE BOTH readCharacters() and countCharactersInFile() methods into a single method. You may also choose
  	 ** to use a LinkedList instead of an array. This modification is optional. If you choose to do this, then you may modify the method header
  	 ** as needed. 
  	**/
	private void readCharacters() {
		this.characters = new Character[this.numCharacters];

        try {
            Scanner reader = new Scanner(this.file);
            int i = 0;
            while (reader.hasNext() && i < numCharacters) { //to aovind the out of bounce error
                String name = reader.next();
                int hp = reader.nextInt(); //copied from cl2
                int atk = reader.nextInt();
                int def = reader.nextInt();

                this.characters[i] = new Character(name, hp, atk, def);
                i++;
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file.");
        }
	} //readCharacters
	
	// TODO: Implement playOptionOne() - DO NOT MODIFY METHOD HEADER
    //SINGLE PLAYER MODE
	public void playOptionOne() {
		Scanner input = new Scanner(System.in);
            System.out.println("--- Single Player Mode ---");
            System.out.print("Enter your name: ");
                String pname = input.nextLine();

            System.out.println("Select your character:");
            this.playerOne = selectCharacter();

            Random rand = new Random();
            this.playerTwo = characters[rand.nextInt(numCharacters)];
                while (playerTwo == playerOne) {                            //no repeating character inr random 
                    playerTwo = characters[rand.nextInt(numCharacters)];
                }//while

        System.out.println(pname + " selected " + playerOne.getName());
        System.out.println("Computer selected " + playerTwo.getName());     //output selections
        System.out.println("--- Battle Start ---");

        while (playerOne.getCurrHp() > 0 && playerTwo.getCurrHp() > 0) {

            System.out.println(pname + "'s turn!");
            System.out.println("1. Attack");
            System.out.println("2. Heal");
            System.out.println("3. Forfeit");

            int action = input.nextInt();

            if (action == 1) {
                playerOne.attack(playerTwo);
            } else if (action == 2) {
                playerOne.heal(numCharacters);
            } else if (action == 3) {
                System.out.println(pname + " forfeited!");
                return; //back to menu
            } //else

            if (playerTwo.getCurrHp() <= 0) {
                System.out.println(playerTwo.getName() + " lost! You win!");
                break; //back to menu
            } //if

// COMPUTER TURN   //copied from cl2
        System.out.println("\nComputer's turn!");

    int compMove = playerTwo.calculateBestMove(playerOne);

    if (compMove == 1) {
        System.out.println(playerTwo.getName() + " attacks!"); //pull name 
        playerTwo.attack(playerOne);
    } else {
        System.out.println(playerTwo.getName() + " heals!"); //pull name 
        playerTwo.heal(numCharacters);
    }   

    System.out.println(playerOne.getName() + " HP now: " + playerOne.getCurrHp()); //print sts

    if (playerOne.getCurrHp() <= 0) {
        System.out.println("You lost! " + playerTwo.getName() + " wins!");
            break;
    }//if


            if (playerOne.getCurrHp() <= 0) {
                System.out.println("You lost! " + playerTwo.getName() + " wins!");
                break;
            } //if
        } //while currhp
	} //play op1

	// TODO: Implement playOptionTwo() - DO NOT MODIFY METHOD HEADER
    public void playOptionTwo() {

    Scanner input = new Scanner(System.in);
    System.out.println("-- Two Player Mode --");

    System.out.print("Player 1 - Enter your name: ");
    String p1 = input.nextLine();
    System.out.println(p1 + ", select your character:");
    this.playerOne = selectCharacter();

    System.out.print("Player 2 - Enter your name: ");
    String p2 = input.nextLine();
    System.out.println(p2 + ", select your character:");
    this.playerTwo = selectCharacter();

    while (playerTwo == playerOne) {
        System.out.println("Character already taken by player 1! Choose another.");
        playerTwo = selectCharacter();
    }

    // Reset HP  
    playerOne.setCurrHp(playerOne.getMaxHP());
    playerTwo.setCurrHp(playerTwo.getMaxHP());

    System.out.println("--- Battle Start ---");

    // Battle loop
    while (playerOne.getCurrHp() > 0 && playerTwo.getCurrHp() > 0) {

        // P1 TURN
        System.out.println(p1 + "'s turn!");
        System.out.println("1. Attack");
        System.out.println("2. Heal");                          //COPIED FROM CL2
        System.out.println("3. Forfeit");

        int action1 = input.nextInt();

        if (action1 == 1) {
            System.out.println(playerOne.getName() + " attacks!");
            playerOne.attack(playerTwo);
        }
        else if (action1 == 2) {
            System.out.println(playerOne.getName() + " heals!");
            playerOne.heal(numCharacters);
        }
        else if (action1 == 3) {
            System.out.println(p1 + " forfeited!");
            System.out.println(p2 + " wins!");
            return;
        }

        System.out.println(playerTwo.getName() + " HP now: " + playerTwo.getCurrHp());

        if (playerTwo.getCurrHp() <= 0) {       //WHEN HP0 YOU LOSE
            System.out.println(playerTwo.getName() + " lost!");
            System.out.println(p1 + " wins!");
            break;
        }

        System.out.println();

    
        // PLAYER 2 TURN
        System.out.println(p2 + "'s turn!");
        System.out.println("1. Attack");
        System.out.println("2. Heal");
        System.out.println("3. Forfeit");

        int action2 = input.nextInt();

        if (action2 == 1) {
            System.out.println(playerTwo.getName() + " attacks!");
            playerTwo.attack(playerOne);
        }
        else if (action2 == 2) {
            System.out.println(playerTwo.getName() + " heals!");
            playerTwo.heal(numCharacters);
        }
        else if (action2 == 3) {
            System.out.println(p2 + " forfeited!");
            System.out.println(p1 + " wins!");
            return;
        }

        System.out.println(playerOne.getName() + " HP now: " + playerOne.getCurrHp());

        if (playerOne.getCurrHp() <= 0) {
            System.out.println(playerOne.getName() + " lost!");
            System.out.println(p2 + " wins!");
            break;
        }

        System.out.println();
    }//while2
}//pley op2



	// TODO: Implement playOptionThree() - DO NOT MODIFY METHOD HEADER
    public int playOptionThree() {
        Random rand = new Random();

    // pick random fighters
    this.playerOne = characters[rand.nextInt(numCharacters)];
    this.playerTwo = characters[rand.nextInt(numCharacters)];

    while (playerTwo == playerOne) {
        playerTwo = characters[rand.nextInt(numCharacters)];
    }

    // reset HP
    playerOne.setCurrHp(playerOne.getMaxHP());
    playerTwo.setCurrHp(playerTwo.getMaxHP());

    System.out.println("-- RECURSIVE BATTLE --");
    System.out.println("Fighter 1: " + playerOne.getName() + " (HP=" + playerOne.getCurrHp() + ")");
    System.out.println("Fighter 2: " + playerTwo.getName() + " (HP=" + playerTwo.getCurrHp() + ")");
    System.out.println(); //blank

    return playRecursively(10);
}



	// TODO: Implement the new game mode logic
	// Implement this method as described in the instructions.
	// COME UP WITH YOUR OWN METHOD NAME, RETURN, AND PARAMETERS
	public void crossUniverseBattle() {

    Scanner input = new Scanner(System.in);
    Random rand = new Random();

    System.out.println("--- CROSS-UNIVERSE BATTLE ---");
    System.out.println("Select your character:");

    // Player selects a character from the current universe
    this.playerOne = selectCharacter();

    String[] files = {"pokemon.txt", "starwars.txt", "marvel.txt", "dc.txt"};

    // Pick a different universe file than the fisrts selected
    String current = this.file.getName();
    String oppFile = files[rand.nextInt(files.length)];
    while (oppFile.equals(current)) {
        oppFile = files[rand.nextInt(files.length)];  //choose again
    }

    // random opponent from  another universe
    Character opponent = null;
    try {
        Scanner r = new Scanner(new File(oppFile));

        int count = 0;
        while (r.hasNextLine()) {
            r.nextLine();
            count++;
        }
        r.close();

        int pick = rand.nextInt(count);

        Scanner r2 = new Scanner(new File(oppFile));
        for (int i = 0; i <= pick; i++) {
            String name = r2.next();
            int hp = r2.nextInt();
            int atk = r2.nextInt();
            int def = r2.nextInt();
            opponent = new Character(name, hp, atk, def);
        }
        r2.close();

    } catch (Exception e) {
        System.out.println("Could not load opponent from alternate universe.");
        return;
    }

    this.playerTwo = opponent;

    // Reset HP
    playerOne.setCurrHp(playerOne.getMaxHP());
    playerTwo.setCurrHp(playerTwo.getMaxHP());

    System.out.println("Your fighter: " + playerOne.getName() + " (HP=" + playerOne.getCurrHp() + ")");
    System.out.println("Opponent from another universe: " + playerTwo.getName() + " (HP=" + playerTwo.getCurrHp() + ")");
    System.out.println("--- BATTLE START ---");

    int round = 1;

    while (playerOne.getCurrHp() > 0 && playerTwo.getCurrHp() > 0) {

        System.out.println("\n--- Round " + round + " ---");

        // PLAYER TURN
        System.out.println("Your turn!");
        System.out.println("1. Attack");
        System.out.println("2. Heal");

        int action = input.nextInt();

        if (action == 1) {
            System.out.println(playerOne.getName() + " attacks!");
            playerOne.attack(playerTwo);
        } else {
            System.out.println(playerOne.getName() + " heals!");
            playerOne.heal(numCharacters);
        }

        System.out.println(playerTwo.getName() + " HP now: " + playerTwo.getCurrHp());

        if (playerTwo.getCurrHp() <= 0) {
            System.out.println(playerTwo.getName() + " has fainted!");
            System.out.println("YOU WIN the Cross-Universe Battle!");
            return;
        }

        // COMPUTER RETURN              copies from player 1 option
        System.out.println("\nOpponent's turn!");

        int move = playerTwo.calculateBestMove(playerOne);

        if (move == 1) {
            System.out.println(playerTwo.getName() + " attacks!");
            playerTwo.attack(playerOne);
        } else {
            System.out.println(playerTwo.getName() + " heals!");
            playerTwo.heal(numCharacters);
        }

        System.out.println(playerOne.getName() + " HP now: " + playerOne.getCurrHp());

        if (playerOne.getCurrHp() <= 0) {
            System.out.println(playerOne.getName() + " has fainted!");
            System.out.println("You lost the Cross-Universe Battle...");
            return;
        }

        round++;
    }
}// crossUniverseBattle


	// TODO: Implement playRecursively() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
    private int playRecursively(int maxRounds) {        //copied from cl2

    // base cases
    if (playerOne.getCurrHp() <= 0) {
        System.out.println(playerOne.getName() + " has fainted!");
        return 2;
    }
    if (playerTwo.getCurrHp() <= 0) {
        System.out.println(playerTwo.getName() + " has fainted!");
        return 1;
    }
    if (maxRounds == 0) {
        System.out.println("Recursive battle ended (max rounds).");
        return -1;
    }

    int round = 11 - maxRounds;
    System.out.println("\n--- Round " + round + " ---");

    // P1 MOVE
    int move1 = playerOne.calculateBestMove(playerTwo);
    if (move1 == 1) {
        System.out.println(playerOne.getName() + " attacks!");
        playerOne.attack(playerTwo);
    } else {
        System.out.println(playerOne.getName() + " heals!");
        playerOne.heal(numCharacters);
    }
    System.out.println(playerTwo.getName() + " HP: " + playerTwo.getCurrHp());

    if (playerTwo.getCurrHp() <= 0) {
        System.out.println(playerTwo.getName() + " has fainted!");
        return 1;
    }

    // P2 MOVE
    Random rand = new Random();
    int move2 = rand.nextInt(2) + 1;
    if (move2 == 1) {
        System.out.println(playerTwo.getName() + " attacks!");
        playerTwo.attack(playerOne);
    } else {
        System.out.println(playerTwo.getName() + " heals!");
        playerTwo.heal(numCharacters);
    }
    System.out.println(playerOne.getName() + " HP: " + playerOne.getCurrHp());

    if (playerOne.getCurrHp() <= 0) {
        System.out.println(playerOne.getName() + " has fainted!");
        return 2;
    }

    return playRecursively(maxRounds - 1);
}//playrecursevely


	// TODO: Implement selectCharacter() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
	private Character selectCharacter() {      //partially copies form character class
	    Scanner input = new Scanner(System.in);

        for (int i = 0; i < numCharacters; i++) {
            System.out.println((i + 1) + ". " + characters[i].toString());
        }

        int choice = 0;
        while (choice < 1 || choice > numCharacters) {
            System.out.print("Select: ");
            if (input.hasNextInt()) {
                choice = input.nextInt();
            } else {
                input.next();
            }//else
        } //while

        return characters[choice - 1];
    } //selectCharacter
  	

	// TODO: Implement any additional methods as needed for game logic.

}