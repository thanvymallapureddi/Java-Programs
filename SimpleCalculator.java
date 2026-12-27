package basicprograms;
import java.util.Scanner;

public class SimpleCalculator {
	
	    public static void main(String[] args) {
	    	int a,b;

	        Scanner sc= new Scanner(System.in);

	        System.out.print("Enter first number: ");
	         a = sc.nextInt();

	        System.out.print("Enter second number: ");
	         b = sc.nextInt();

	        System.out.println("1. Addition");
	        System.out.println("2. Subtraction");
	        System.out.println("3. Multiplication");
	        System.out.println("4. Division");

	        System.out.print("Enter your choice: ");
	        int ch = sc.nextInt();

	        switch(ch) {
	            case 1:
	                System.out.println("Result = " + (a+b));
	                break;

	            case 2:
	                System.out.println("Result = " + (a-b));
	                break;

	            case 3:
	                System.out.println("Result = " + (a*b));
	                break;

	            case 4:
	                if(b != 0)
	                    System.out.println("Result = " + (a/b));
	                else
	                    System.out.println("Cannot divide by zero");
	                break;

	            default:
	                System.out.println("Invalid choice");
	        }
	    }
	}


}
