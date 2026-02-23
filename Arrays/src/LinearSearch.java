
public class LinearSearch {
	public static boolean LinearSearch(int[] arr,int x) {
		boolean flag=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==x) {
				flag=true;
			}
		}
		return flag;
	}
	
	public static boolean LinearSearch_recursive(int arr[],int x) {
		boolean flag=false;
		if(arr.length==1) {
			if(arr[0]==x) {
				return true;
			}else {
				return false;
			}
		}
		else if(arr[arr.length-1]==x) {
			return true;
		}
		int[] newarr=new int[arr.length-1];
		for(int i=0;i<arr.length-1;i++) {
			newarr[i]=arr[i];
		}
		return LinearSearch_recursive(newarr,x);
	}
	public static void main(String[] args) {
		int arr[]= {2,7,5,9,34};
		int x=9;
		System.out.println(LinearSearch(arr,x));
		System.out.println(LinearSearch_recursive(arr,x));

	}

}
