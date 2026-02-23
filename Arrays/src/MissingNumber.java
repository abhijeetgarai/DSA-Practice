import java.util.*;
public class MissingNumber {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,6,7,8};
        int n = arr.length;
        int expected_sum=n*(n+1)/2;
        int actual_sum=0;
        for (int i = 0; i < n; i++) {
            if(arr[i]>0 && arr[i]<=n){
                actual_sum+=arr[i];
            }
        }

        int missing_num=(expected_sum-actual_sum);
        System.out.println("missing num "+missing_num);
    }
}
