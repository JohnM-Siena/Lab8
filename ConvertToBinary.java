package Lab8;
import java.util.Scanner;


/**
 * Takes an input postive singed 32 bit integer in the terminal
 * and prints a String representation of it in Binary.
 *
 * @author John Manuyag
 * @version 12/2/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner user = new Scanner(System.in);
        String input;
        boolean done = false;
        //Input loop
        do{
            System.out.print(
            "Enter an integer from [0, 2147483647] or enter done to end: ");
            input = user.next();
            
            if(input.compareToIgnoreCase("done") == 0){
                done = true;
            }
            else{
                //do algo
                
                
                //restart loop
                System.out.println("Press Enter key to continue");
                user.nextLine();
            }
        }
        while(!done);
        
        user.close();
    }
}