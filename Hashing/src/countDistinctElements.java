import java.util.*;
public class countDistinctElements {

	public static void main(String[] args) {
		int arr[]= {1,1,2,4,2,7,1,5,3,2,7,3};   //distinct elements=6
		int n=arr.length;
		TreeSet<Integer> ts=new TreeSet<>();
		for(int i=0;i<n;i++) {
			ts.add(arr[i]);
		}
		int size=0;
		for(int j:ts) {
			size++;
		}
		System.out.println("No of distinct elements:"+size);
	}

}
