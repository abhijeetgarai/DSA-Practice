public class QuickSort {
    public static void Sort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int pivot = partition(arr, start, end);
        Sort(arr, start, pivot - 1);
        Sort(arr, pivot + 1, end);
    }

    public static int partition(int[] arr, int start, int end) {
        int pivot = arr[end];
        int pos = start; // Initialize pos to start index
        for (int i = start; i < end; i++) {
            if (arr[i] < pivot) {
                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
        }
        // Place the pivot in the correct position
        int temp = arr[pos];
        arr[pos] = arr[end];
        arr[end] = temp;
        return pos;
    }

    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 5, 8, 1};
        Sort(arr, 0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
