public class MoveNegativeNumbers {

	public static void main(String[] args) {
		int arr[]= {2,3,8,-1,8,-5,6,-14};
		int ans[]=new int[arr.length];
		int k=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
				ans[k]=arr[i];
				k++;
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>=0) {
				ans[k]=arr[i];
				k++;
			}
		}
			
	}
}

