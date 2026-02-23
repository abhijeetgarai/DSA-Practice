
public class BinarySearch {
	public static boolean BinarySearch(int[] arr,int x) {
		boolean flag=false;
		int start=0;
		int end=arr.length-1;
		while(start<=end) {
			int m=(start+end)/2;
			if(arr[m]==x) {
				flag=true;
			}
			else if(x<arr[m]) {
				end=m-1;
			}
			else {
				start=m+1;
			}
		}
		return flag;
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int x=3;
		System.out.println(BinarySearch(arr,x));
	}
}
