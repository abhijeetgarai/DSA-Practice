import java.util.*;
public class SelectionSort {
	public static void SelectionSorting(int arr[]){
		for(int i=0;i<arr.length;i++) {
			int min=i;
			for(int j=i;j<arr.length;i++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
	}
	public static void main(String[] args) {
		int arr[]= {2,7,0,1,12};
		SelectionSorting(arr);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	
	}

}
