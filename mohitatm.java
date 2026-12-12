import java.util.ArrayList;
import java.util.Scanner;

class mohitatm{

static double balance = 10000.0;
static int correctPin = 2323;
static ArrayList<String>  transactions = new ArrayList<>();
public static void main(String[] args){
    Scanner sc  = new Scanner(System.in);
    int attempts = 0;
    boolean isAuthenticated = false;
    
    System.out.println("==== WELCOME TO  ATM ====");

    // PIN

    while (attempts < 3) {
        System.out.print("enter your four digit pin:");
        int enteredPin = sc.nextInt();

        if (enteredPin == correctPin) {
            isAuthenticated = true;
            break;
        } else {
            attempts++;
            System.out.println("wrong pin! chance only: " + ( 3 - attempts));

        }
    }

    if (! isAuthenticated) {
        System.out.println("3 wrong attempts! your card is block.");
        return;

    }


    // MAIN LOOP

    while (true){
        System.out.println("\n--- ATM MAIN MENU---");
        System.out.println("1. check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Mini statement (Transaction History");
        System.out.println("5. Exit");
        System.out.print(" select your choice(1-5):");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                checkBalance();
            break;
            case 2:
                System.out.print("Enter the amount to deposit: $");
                double depAmount = sc.nextDouble();
                deposit(depAmount);
                break;
                case 3:
                    System.out.print("enter the amount to withdraw: $");
                    double withAmount = sc.nextDouble();
                    withdraw(withAmount);
                    break;
                    case 4:
                        showMiniStatement();
                        break;
                case 5:
                    System.out.println("Thanks for use the mohit atm! bye.");
                    sc.close();
                    return;
                    default:
                    System.out.println("Invalid choice! please select the 1 to 5.");



        }
    }
}

// BALANCE CHECK

public static void  checkBalance() {
    System.out.println("Your current balance is $" + balance);

}

// DEPOSIT MONEY

public static void deposit(double amount) {
    if (amount > 0) {
        balance += amount;
        transactions.add("Deposited: +$" +amount);
        System.out.println("$" + amount + " successfully deposit!");
        checkBalance();

    } else {
         System.out.println(" Invalid amount ! Enter the amount above 0.");


    }
}

//withraw the money

public static void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
        balance -= amount;
        transactions.add("Withdraw: -$" + " successfully withdraw!");
        checkBalance();
    } else if (amount > balance) {

System.out.println("Insufficient Balance! Do not have much money in your account.");
    } else {
        System.out.println("Invalid amount!");
    
    }
    
    }


//  MINI STATEMENT 

public static void showMiniStatement() {
    System.out.println("\n---MIMI STATEMENT---");
     if (transactions.isEmpty()) {
        System.out.println("No transaction .");
     } else {
        for (String t: transactions) { 
            System.out.println(t);

        }
     } 
    }

}


