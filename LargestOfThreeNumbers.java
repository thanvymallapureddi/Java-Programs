package basicprograms;
import java.util.Scanner;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter three numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if (a == b && b == c) {
            System.out.println("All three numbers are equal");
        }
        else if (a == b || b == c || a == c) {
            System.out.println("Any two numbers are equal");

            if (a >= b && a >= c)
                System.out.println("Largest = " + a);
            else if (b >= a && b >= c)
                System.out.println("Largest = " + b);
            else
                System.out.println("Largest = " + c);
        }
        else {
            if (a > b && a > c)
                System.out.println("Largest = " + a);
            else if (b > a && b > c)
                System.out.println("Largest = " + b);
            else
                System.out.println("Largest = " + c);
        }

        sc.close();
    }
}


