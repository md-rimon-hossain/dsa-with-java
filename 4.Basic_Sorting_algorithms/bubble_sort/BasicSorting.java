public class BasicSorting {

    public static void bubbleSort(int[] num) {
        int n = num.length;
        for (int turn = 0; turn < n - 1; turn++){

            int swaps = 0;
            for(int j = 0; j < n - 1 - turn; j++){
                if(num[j] > num[j + 1]){
                    // swap 
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                    swaps++;
                }
                
                if(swaps == 0){
                    break;  
                }
            }
        }
    }

    public static void printArray(int[] num) {
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
    }

    public static void main(String[] args) {
        int num[] =  {5,4, 1, 3, 2};
        bubbleSort(num);
        printArray(num);
        int alreadySorted[] = {1, 2, 3, 4, 5};
        bubbleSort(alreadySorted);
        printArray(alreadySorted);

        
    }
}
