import java.util.Scanner;

/**
 * Main Method asks for terminal user input of an equation 
 * post fix style and returns its input. Will keep asking for input
 * until "done" is inputted
 * 
 * Warning: Assumes good spaced input (EX. 9 3 5 * + 10 6 - /)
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
            input = user.nextLine();
            
            if(input.compareToIgnoreCase("done") == 0){
                done = true;
            }
            else{
                //do algo
                double result = 0;
                Stack<String> values = new Stack<String>();
                String[] expression = input.split(" ");
                for(int i = 0; i < expression.length; i++){
                    switch (expression[i]){
                        case "+": values.push(String.valueOf(
                        Double.valueOf(values.pop()) + 
                        Double.valueOf(values.pop()))); break;
                        
                        case "-": 
                        double toSubtract = Double.valueOf(values.pop());
                        values.push(String.valueOf(
                        Double.valueOf(values.pop()) - toSubtract)); break;
                        
                        case "*": values.push(String.valueOf(
                        Double.valueOf(values.pop()) * 
                        Double.valueOf(values.pop()))); break;
                        
                        case "/": 
                        double divisor = Double.valueOf(values.pop());
                        values.push(String.valueOf(
                        Double.valueOf(values.pop()) / divisor)); break;
                        
                        default: values.push(expression[i]); break;
                    }   
                }
                result = Double.valueOf(values.pop());
                
                //Print result
                System.out.print("The expression " + input + " results in: " + result);
                System.out.println();
                
                //restart loop
                System.out.println("Press Enter key to continue");
                user.nextLine();
            }
        }
        while(!done);
        
        user.close();
    }
}