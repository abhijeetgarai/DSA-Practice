
public class LargestElement {
	public static int MaxElem(int arr[]) {
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {
		int arr[]= {2,9,1,5,11,5};
		System.out.println(MaxElem(arr));
	}

}
