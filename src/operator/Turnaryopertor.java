package operator;
import java.util.Scanner;
//used for desion makiing 
public class Turnaryopertor {
	
	public static void  main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//nested statement
		System.out.println("Enter your num ...");
		int marks = sc.nextInt();
		String result=((marks>=90) ?"A":
			(marks>=75)? "B":
				(marks>50)? "c" :"fail");
		System.out.println(result);
		
		
		
		
//		System.out.println("Enter your num ...");
//		int num = sc.nextInt();
//		
//		String x= num % 2== 0 ? "Even ":"Odd";
//		System.out.println(x);
//	
		
		
		
		
		
		
//		System.out.println("Enter your age ...");
//		int age = sc.nextInt();
//		
//		String x= age >= 18? "Eligible for voting ":"Not eligible for voting ";
//		System.out.println(x);
//	// system.out.println(	age >= 18? "Eligible for voting ":"Not eligible for voting ");
//		
		
		
		
		
		
		
		
		
//		int num1 = 2;
//		int num2 = 4;
//		String result = num1 < num2 ? "hello":"hi";
//		System.out.println(result)	;
//		
//		
//		
//		if(num1<num2) {
//			System.out.println("hello");
//			
//		}else {
//			System.out.println("hi")	;}
		}
		}


