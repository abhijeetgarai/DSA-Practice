
public class LargestSumContiguousSubArray {

	public static int findMaxSubarraySum(int[] arr) {
		int maxSum = arr[0];  
		int currentSum = arr[0];  

		for (int i = 1; i < arr.length; i++) {
			currentSum = Math.max(arr[i], currentSum + arr[i]);
			maxSum = Math.max(maxSum, currentSum);
		}
		return maxSum;
	}

	public static void main(String[] args) {
		 int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		 int maxSubarraySum = findMaxSubarraySum(arr);
		 System.out.println("The largest sum of the contiguous subarray is: " + maxSubarraySum);
	}

}
