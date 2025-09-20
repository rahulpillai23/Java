import java.util.*;
public class rockPaperScissors {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println(" ------ Welcome to Rock Paper Scissors ------ \n");
        System.out.println("Enter 'start' to begin");
        String wish = scan.next();
        if(wish.equalsIgnoreCase("start")){
            
            Random rand = new Random();
            boolean isRunning = true;
            int playerScore = 0;
            int compScore = 0;
            while(isRunning == true){
                System.out.println("\n ..How to Play..");
                System.out.println("For playing ROCK enter 1");
                System.out.println("For playing SCISSOR enter 2");
                System.out.println("For playing PAPER enter 3");
                System.out.println("For playing Exit enter 4");
                System.out.print("\n Enter your play choice = ");
                int player = scan.nextInt();
                int computer = rand.nextInt(1,4);
                if(player == 4){
                    System.out.println("...Final Scores...");
                    System.out.println("Player Score = " + playerScore + " vs Computer Score = " + compScore);
                    System.out.println("\n ...Hope you enjoyed...");
                    isRunning = false;
                }
                else if(player == computer){
                    System.out.println("It's a Draw!!");
                    System.out.println("Player Score = " + playerScore + " vs Computer Score = " + compScore );
                }
                else if((player == 1 && computer == 2) || (player == 2 && computer == 3) || (player == 3 && computer == 1)){
                    System.out.println("Bravo You Win!!");
                    playerScore++;
                    System.out.println("Player Score = " + playerScore + " vs Computer Score = " + compScore);
                }
                else{
                    System.out.println("Oops You Lose!!");
                    compScore++;
                    System.out.println("Player Score = " + playerScore + " vs Computer Score = " + compScore);
                }
            }
        }
        else{
            System.out.println("Enter valid response.. :)");
        }
        scan.close();
    }

}
