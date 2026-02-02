import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter n:");
		int n =sc.nextInt();
		
		int a=0,b=1;
		System.out.print(a + " " + b + " " );
		for(int i=1;i<n-1;i++) {
			int next=a+b;
			a=b;
			b=next;
			System.out.print(" " + next + " " );
			
			
		}

	}

}
