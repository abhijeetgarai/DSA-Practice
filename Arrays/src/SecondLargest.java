
public class SecondLargest {
	public static int SecondLarge(int arr[] ){
		int max=arr[0];
		int max2=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {

			if(arr[i]>max2 && arr[i]<max) {
				max2=arr[i];
			}
		}
		return max2;
	}
	public static void main(String[] args) {
		int arr[]= {2,5,9,11,7};
		System.out.println(SecondLarge(arr));
	}

}
