import java.util.Scanner;
public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch;
		int n;
		System.out.print("Enter the character : ");
		ch = sc.next().charAt(0);
		System.out.print("Enter the number of times to print the character : ");
		n = sc.nextInt();
		for(int i=0;i<n;i++) {
			System.out.print(ch);
		}
		sc.close();
	}
}
