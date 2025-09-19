import java.util.*;
public class begbankingProgram {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        double balance = 0;
        boolean exit = true;

        while(exit){
            System.out.println("\n ------ Welcome to the bank!! ------");
            System.out.println("Select from the following...");
            System.out.println("Enter 1 for balance");
            System.out.println("Enter 2 for deposit");
            System.out.println("Enter 3 for withdrawal");
            System.out.println("Enter 4 to EXIT \n");
            
            System.out.print("Type a choice to perform.. = ");
            int choice = scan.nextInt();
                switch(choice){
                     case 1 -> System.out.println("\n You have "+ balance + " rupees left in your account. \n" );
                     case 2 -> {
                        double dep = deposit();
                        balance = balance + dep;
                        if(dep > 0){
                            System.out.println("\n Amount of " + dep + " rupees has been deposited successfullycls..");
                        }
                        else{
                            System.out.println("\n Amount to be deposited cannot be less than 0 :(");
                        }
                    }
                     case 3 -> {
                        double with = withdraw(balance);
                        balance = balance - with;
                        if(with!= 0){
                            System.out.println("\n Withdrawal of " + with + " rupees was successful :)");
                        }
                        else{
                            System.out.println("\n Amount couldn't be withdrawn! Please check the balance and re-enter amount :(");
                        }
                        
                    
                    }
                     case 4 -> exit = false;
                     default -> System.out.println("Enter a valid choice!!");
                }
                System.out.println("\n ------ Thank you :) ------ \n");
        }
    }
    static double deposit(){
        System.out.print("\n Enter the amount you want to deposit in your account.. = ");
        double dep = scan.nextDouble();
        if(dep > 0){
            return dep;
        }
        else{
            return 0;
        }
    }
    
    static double withdraw(double balance){
        System.out.print("Enter the amount you want to withdraw from your account.. = ");
        double with = scan.nextDouble();
        if(with > 0 && balance > 0 && with < balance){
            return with;
        }
        else{
            return 0;
        }
    }

}
