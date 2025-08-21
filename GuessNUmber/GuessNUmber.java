package GuessNUmber;

//import files
import java.util.Scanner;
import java.util.Random;

public class GuessNUmber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("welcome to our guess game");
        System.out.println("please can you guess any nubmer from 1 to 100");

     //variable number that is choosen by computer
    int Secretnumber = rand.nextInt(100) + 1;
    int guess;
    
   
    do{
   System.out.println("andika namba yako hapa");
     guess = input.nextInt();
 
      if (guess > Secretnumber){
        System.out.println("to high from expected value");
        
      }
        else if(guess < Secretnumber){
            System.out.println("too low from expected value");
        }

        else{
            System.out.println("ndio yenyewe correctly");
        }
      }
    
    while (guess!=Secretnumber) ;

    input.close();
        

    }
}
