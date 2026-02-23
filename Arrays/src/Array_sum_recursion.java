
public class Array_sum_recursion {
public static int sum(int[] arr) {
	if(arr.length==1) {
		return arr[0];
	}
	int[] newarr=new int[arr.length-1];
	for(int i=0;i<arr.length-1;i++) {
		newarr[i]=arr[i];
	}
	return arr[arr.length-1]+sum(newarr);
}
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		System.out.println(sum(arr));
	}

}
