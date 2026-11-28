public class SelectionSort {

    public static void selectionSort(int[] num){
        for(int i = 0; i < num.length - 1; i++){
            int minIndex = i;

            for(int j = i + 1; j < num.length; j++){
                if(num[minIndex] > num[j]){
                    minIndex = j;
                }
            }

            // swap 
            int temp = num[minIndex];
            num[minIndex] = num[i];
            num[i] = temp;
        }
    }
  
    public static void printSortedArray(int[] num) {
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
    }

    public static void main(String[] args) {
        int num[] =  {5,4, 1, 3, 2};
        selectionSort(num);
        printSortedArray(num);
        
    }
}
