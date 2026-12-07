import java.util.Scanner;

/**
 * Main Method asks for terminal user input of an equation 
 * post fix style and returns its input. Will keep asking for input
 * until "done" is inputted
 *
 * @author John Manuyag
 * @version 12/7/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner user = new Scanner(System.in);
        String input;
        boolean done = false;
        //Input loop
        do{
            System.out.print(
            "Enter an expression in post-fix notation or enter done to end: ");
            input = user.next();
            
            if(input.compareToIgnoreCase("done") == 0){
                done = true;
            }
            else{
                //do algo
                int result = 0;
                Stack<Character> values = new Stack<Character>();
                char[] expression = input.toCharArray();
                for(int i = 0; i < expression.length; i++){
                    switch (expression[i]){
                        case ' ': break;
                        
                        default: values.push(expression[i]); break;
                    }
                        
                    }
                
                //Print result
                System.out.print("The expression " + input + "results in: " + result);
                System.out.println();
                
                //restart loop
                System.out.println("Press Enter key to continue");
                user.nextLine();
                System.out.println();
            }
        }
        while(!done);
        
        user.close();
    }
}