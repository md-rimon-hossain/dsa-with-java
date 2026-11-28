import java.util.Arrays;

public class PracticeSort {

    public static void bubbleSort(int[] arr) {

        int arrayLength = arr.length;

        for (int i = 0; i < arrayLength - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < arrayLength - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public static void selectionSort(int[] arr) {
        int arrayLength = arr.length;
        for (int i = 0; i < arrayLength - 1; i++) {
            int currentMinIndex = i;

            for (int j = i + 1; j < arrayLength; j++) {
                if (arr[j] > arr[currentMinIndex]) {
                    currentMinIndex = j;
                }
            }

            int temp = arr[currentMinIndex];
            arr[currentMinIndex] = arr[i];
            arr[i] = temp;
        }
    }


    


    public static void main(String[] args) {
        int arr[] = { 3, 6, 2, 1, 8, 7, 4, 5, 3, 1 };
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}