
public class MoveZerosToEnd {

	public static void main(String[] args) {
		int arr[]={3,6,0,6,0,4,9,0,1,0,0};
		int nonzero=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[nonzero];
				arr[nonzero]=temp;
				nonzero++;
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
