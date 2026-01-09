public class Sorting {

    public static void main(String[] args) {
        int [] arr = {64, 34, 25, 81, 12, 22, 11, 90};
        // bubbleSort(arr);
        // System.out.println("Sorted array using Bubble Sort:");
        // printArray(arr);

        System.out.println("--------------------------");
        int [] arr2 = {64, 34, 25, 81, 12, 22, 11, 90};
        selectionSort(arr2);
        System.out.println("Sorted array using Selection Sort:");
        printArray(arr2);
    }
    private static void swap(int [] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    public static void bubbleSort(int [] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++){
            for (int j = 0; j < n - i - 1; j++){
               if (arr[j] > arr[j + 1]){
                swap(arr, j, j + 1);
                }
            }
            printArray(arr);
        }
    }

    public static void selectionSort(int [] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            swap(arr, i, minIndex);
            printArray(arr);
        }
    }

    public static void printArray(int [] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    
}
