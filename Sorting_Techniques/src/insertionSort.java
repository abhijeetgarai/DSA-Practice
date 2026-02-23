
public class insertionSort {
	public static void InsertionSort(int arr[]) {
		int n=arr.length;
		for(int i=0;i<n;i++) {
			int j=i;
			while(j>0 && arr[j]<arr[j-1]) {
				int temp=arr[j];
				arr[j]=arr[j-1];
				arr[j-1]=temp;
				j--;
			}
		}
	}
	public static void main(String[] args) {
		int arr[]= {2,76,3,5,1};
		InsertionSort(arr);
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
	}

}
