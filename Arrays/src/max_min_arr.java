public class max_min_arr {
    public static void main(String[] args) {
        int[]arr ={1,2,3,4,5};
        int result[]=new int[arr.length];
        int minIndex=arr[0];
        int maxIndex=arr[arr.length-1];
        boolean counter=true;
        for(int i=0;i<arr.length;i++) {
        	if(counter) {
        		result[i]=maxIndex;
        		maxIndex--;
        	}
        	else {
        		result[i]=minIndex;
        		minIndex++;
        	}
        	counter=false;
        }
        System.out.print("Initial array:");        
        for (int no : arr) {
            System.out.print(no + " ");
        }
        System.out.println();
        System.out.print("Rearranged array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
       
    }
}

