
//(int)(Math.random() * (max - min + 1)) + min
import java.util.Scanner;
public class NumberGuessingGame {
    // ---------- ANSI FORMATTING (CLASS LEVEL ONLY) ----------
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    // Text colors
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String WHITE = "\u001B[37m";

    // Background colors
    public static final String BG_BLUE = "\u001B[44m";
    public static final String BG_BLACK = "\u001B[40m";

    // --------------------------------------------------------

    public static void numberGuessingGame(Scanner sc){
        
        int number=(int)(Math.random()*100)+1;           //1-100
        int attempts=5;

        System.out.println(BG_BLUE + WHITE +"  WELCOME TO THE NUMBER GUESSING GAME  " + RESET);
        System.out.println(CYAN+"A number is chosen between 1 and 100."+RESET);

        System.out.println(YELLOW +"You have " + attempts +" attempts to guess the correct number."+RESET);

        for(int i=0;i<attempts;i++){

            System.out.print(WHITE + "Enter your guess: " + RESET);
            int guess = sc.nextInt();
            if(guess==number){
                System.out.println(GREEN + BOLD +"Congratulations! You guessed the correct number."+ RESET);
                return;
            }
            else if (guess < number) {
                System.out.println(CYAN+"Hint: The number is greater than " + guess+"."+RESET);
            }
            else {
                System.out.println(CYAN+"Hint: The number is less than " + guess+"."+RESET);
            }
        }
        
        System.out.println(RED + BOLD +"All attempts have been completed. The correct number was: "+ number+RESET);

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String choice;
        do{
            numberGuessingGame(sc);
            System.out.println("--------------------------------------------------------------");
            System.out.println(CYAN+"Would you like to continue? Please enter 'yes' or 'no': "+RESET);
            choice=sc.next();
            System.out.println("--------------------------------------------------------------\n\n");

        }while(choice.equalsIgnoreCase("yes"));

        System.out.println(GREEN + BOLD +"Thank you for playing the Number Guessing Game!"+ RESET);


        sc.close();
        
        
    }
    
}
