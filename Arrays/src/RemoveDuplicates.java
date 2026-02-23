//Using ArrayList

import java.util.*;
public class RemoveDuplicates{
	public static ArrayList RemoveDuplicate(int arr[]) {
		ArrayList<Integer> result=new ArrayList<>();
		result.add(arr[0]);
		for(int i=1;i<arr.length;i++) {
			if(arr[i]!=arr[i-1]) {
				result.add(arr[i]);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		int arr[]= {1,2,2,3,4,4,4,4,5,6,6,6};
		ArrayList <Integer> ans=RemoveDuplicate(arr);
		for(int i:ans) {
			System.out.println(i);
		}
		
	}
}


// Using Normal method 
//public class RemoveDuplicates{
//	public static int RemoveDuplicate(int arr[]) {
//		int i=0;
//		for(int j=1;j<arr.length;j++) {
//			if(arr[i]!=arr[j]) {
//				i++;
//				arr[i]=arr[j];
//			}
//		}
//		return i+1;
//	}
//	public static void main(String[] args) {
//		int arr[]= {1,2,2,2,3,4,4,5,6,6};
//		int k=RemoveDuplicate(arr);
//		for(int i=0;i<k;i++) {
//			System.out.println(arr[i]);
//		}
//	}
//}






