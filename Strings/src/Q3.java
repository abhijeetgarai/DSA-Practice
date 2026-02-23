import java.util.*;
public class Q3 {

	public static void main(String[] args) {
		StringBuffer str=new StringBuffer("Hello");
		Scanner s=new Scanner(System.in);
		while(true) {
			System.out.println("Choose the operation to be done: ");
			System.out.println("1. Append a String ");
			System.out.println("2. Insert a given string at a specified index within the existing text ");
			System.out.println("3. Reverse a String ");
			int ch=s.nextInt();

			switch(ch) {
			case 1:
				System.out.println("Enter the number which you want to append: ");
				String str1=s.next();
				System.out.println("After appending "+str.append(str1));
				break;
			case 2:
				System.out.println("Enter the index ");
				int index=s.nextInt();
				System.out.println("Enter the String ");
				String str2=s.next();
				try {
					System.out.println("New string: "+str.insert(index,str2));
				}
				catch(StringIndexOutOfBoundsException e){
					System.out.println("Invalid index");
				}
				break;
			case 3:
				String rev="";
				for(int i=str.length()-1;i>=0;i--) {
					rev+=str.charAt(i);
				}
				System.out.println("Reversed string: "+rev);
				System.out.println("Reversed string: "+str.reverse());

				break;
			default:
				System.out.println("Invalid number entered. Please enter valid option. ");
				break;
			}
		}
	}

}
