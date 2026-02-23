import java.util.*;
public class count_digits {
	public static void main(String[] args) {
		int n=21133;
		int c=0;
		while(n>0) {
			c++;
			n=n/10;
		}
		System.out.println(c);
}

}
