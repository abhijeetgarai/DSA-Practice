import java.util.*;
public class palindrome {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		System.out.println("Enter the number");
		int n=s.nextInt();
		int num=n;
		int x=0;
		while(n>0) {
			int r=n%10;
			x=x*10+r;
			n=n/10;
		}
		String result= (num==x)?"palindrome":"not palindrome";
		System.out.println(result);
	}

}
