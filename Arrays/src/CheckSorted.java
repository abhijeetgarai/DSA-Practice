
public class CheckSorted {
	public static boolean IsSorted(int arr[]) {
		Boolean result=false;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>arr[i-1]) {
				result=true;
			}
		}
		return result;
	}
	public static void main(String[] args) {
		int arr[]= {2,7,9,45,88};
		System.out.println(IsSorted(arr));
	}

}
