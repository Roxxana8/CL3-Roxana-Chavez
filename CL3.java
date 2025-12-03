import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class CL3{
  // TODO: IMPLEMENT main() METHOD LOGIC TO CREATE A GAME AND INTERACT WITH THE USER
  public static void main(String[] args) {

Scanner input = new Scanner(System.in);
  Game game = new Game(); //object //actual game
  boolean running = true;

  System.out.println(); //blank
  System.out.println("Welcome to the Ultimate Multiverse Battle Simulator! ");
  System.out.println(); //blank

  game.setupGame();

  while (running) {   //changes from valid to running bc it was confusing 

  System.out.println("Please select a game option: ");
  System.out.println("- 1. Single player mode");
  System.out.println("- 2. Two player mode");
  System.out.println("- 3. Watch a recursive battle");
  System.out.println("- 4. Cross-Universe Battle");
  System.out.println("- 5. Change Universe");
  System.out.println("- 6. Exit Game");
        
    int selection = 0;
      if (input.hasNextInt()) {
          selection = input.nextInt();
      } else {
          input.next();
            System.out.println("Invalid input.");
      continue;
      } //else

    System.out.println(); //blank

  if (selection == 1) {
      game.playOptionOne();
  }
  
  else if (selection == 2) {
    game.playOptionTwo();
  }
  
else if (selection == 3) {
    int result = game.playOptionThree();
      if (result == -1) { //if the opponents die at th same time 
        System.out.println("The recursive battle ended in a TIE.");
  }

  else if (result == 1) {
    System.out.println(game.playerOne.getName() + " wins the recursive battle!");
  } 

  else if (result == 2) {
    System.out.println(game.playerTwo.getName() + " wins the recursive battle!");
  }//else fi 2 form op3

} //else if from option 3

  else if (selection == 4) {
    game.crossUniverseBattle();
  }

  else if (selection == 5) {
    System.out.println("--- Changing Universe ---");
      game.setupGame();
  }
  
  else if (selection == 6) {
    System.out.println("Exiting game...");
      running = false;
  }
          
  else {
    System.out.println("Invalid option. Try again.");
  }//else

  System.out.println(); //blank para que no se empalme
     
    }   //while
    
  } //main
  // TODO: Implement any additional methods as needed for CL3 logic.
}//cl3 class