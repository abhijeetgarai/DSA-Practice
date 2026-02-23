
public class palindrome_numbers {

	public static void main(String[] args) {
		int num=12321; int temp=num;
		int n=0;
		while(num>0) {
			int r=num%10;
			n=n*10+r;
			num=num/10;
		}
		if(temp==n) {
			System.out.println("Palindrome");	
		}
		else {
			System.out.println("Not palindrome");
		}
	}

}
