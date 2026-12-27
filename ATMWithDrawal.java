package basicprograms;
import java.util.Scanner;

public class ATMWithDrawal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance, amount;

        System.out.print("Enter account balance: ");
        balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        amount = sc.nextDouble();

        if (amount > 0) {
            if (amount % 100 == 0) {
                if (amount <= balance) {
                    balance = balance - amount;

                    System.out.println("Withdrawal Successful");
                    System.out.println("Remaining Balance = " + balance);
                }
                else {
                    System.out.println("Insufficient Balance");
                }
            }
            else {
                System.out.println("Amount must be a multiple of 100");
            }
        }
        else {
            System.out.println("Invalid Withdrawal Amount");
        }

        sc.close();
    }
}



