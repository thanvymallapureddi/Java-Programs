package basicprograms;
import java.util.Scanner;

public class MarksAndGrade {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m1,m2,m3,m4,m5,percentage;
		System.out.println("enter marks1");
		m1=sc.nextInt();
		
		System.out.println("enter marks2");
		m2=sc.nextInt();
		System.out.println("enter marks3");
		m3=sc.nextInt();
		System.out.println("enter marks4");
		m4=sc.nextInt();
		System.out.println("entter marks5");
		m5=sc.nextInt();
		percentage=(m1+m2+m3+m4+m5)/5;
		if(percentage>=90 && percentage<=100)
			System.out.println("grade A");
		else if(percentage>=80 && percentage<90)
			System.out.println("grade B");
		else if(percentage>=70 && percentage<80)
			System.out.println("grade c");
		else if(percentage>=60 && percentage<70)
			System.out.println("grade D");
		else if(percentage>=50 && percentage<60)
			System.out.println("grade E");
		else if(percentage<50)
			System.out.println("fail");
		else
			System.out.println("enter valid marks");
		
		

	}

}
