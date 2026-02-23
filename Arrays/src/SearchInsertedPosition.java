import java.util.*;
public class SearchInsertedPosition {
	public static int Search(int arr[],int target) {
		int i=0;
		int j=arr.length-1;
		int index;
		while(i<=j) {
			int mid=(i+j)/2;
			if(arr[mid]==target) {
				index=mid;
			}
			else if(arr[mid]>target) {
				j=mid-1;
			}
			else {
				i=mid+1;
			}
		}
		return i;
	}
	public static void main(String[] args) {
		int arr[]= {1,3,6,7};
		System.out.println(Search(arr,8));
	}

}
