import java.util.*;
public class MaxSubarrayWithSumZero {

	public static void main(String[] args) {
		int arr[]= {15,-2,2,-8,1,7,10,23};
		int sum=0;
		int len=0;
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int j=0;j<arr.length;j++) {
			sum+=arr[j];
			if(sum==0) {
				len=j+1;
			}
			if(map.containsKey(sum)) {
				len=Math.max(len, j-map.get(sum));
			}
			else {
				map.put(sum,j);
			}
		}
		System.out.println(len);
	}

}
