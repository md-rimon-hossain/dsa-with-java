
public class insertion {
 
    public static void insertionSort(int[] arr){
 
        for(int i = 1; i < arr.length; i++){
            
            int current = arr[i];
            int previous = i - 1;
            
            while(previous >=0 && arr[previous] > current){
                arr[previous + 1] = arr[previous];
                previous--;
            }

            arr[previous + 1] = current;
        }

    }

    public static void printSortedArray(int[] num) {
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
    }

    public static void main(String[] args) {
        int num[] = { 5, 4, 1, 3, 2 };
        insertionSort(num);
        printSortedArray(num);
    }

}
