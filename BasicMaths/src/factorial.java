import java.util.*;
public class factorial {
	public static int iterative(int n) {
		int res=1;
		for(int i=2;i<=n;i++) {
			res=res*i;
		}
		return res;
	}
	public static int recursive(int n) {
		if(n==1 || n==0) {
			return 1;
		}
		return n* recursive(n-1);
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		System.out.println(iterative(n));
		System.out.println(recursive(n));
		
	}

}
