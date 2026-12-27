package basicprograms;
import java.util.Scanner;


public class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount, discount, discountAmount, finalAmount;

        System.out.print("Enter purchase amount: ");
        amount = sc.nextDouble();

        if (amount < 1000) {
            discount = 0;
        }
        else if (amount < 5000) {
            discount = 5;
        }
        else if (amount < 10000) {
            discount = 10;
        }
        else {
            discount = 15;
        }

        discountAmount = amount * discount / 100;
        finalAmount = amount - discountAmount;

        System.out.println("Original Amount = " + amount);
        System.out.println("Discount = " + discount + "%");
        System.out.println("Discount Amount = " + discountAmount);
        System.out.println("Final Amount = " + finalAmount);

        sc.close();
    }
}



