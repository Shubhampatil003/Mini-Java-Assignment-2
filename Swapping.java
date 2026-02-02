import java.util.Scanner;

public class Swapping {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter 1st Number :");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Number :");
		int b = sc.nextInt();
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After Swapping :");
		System.out.println("First Number Will be : " + a);
		System.out.println("Second Number Will be : " + b);

	}

}
