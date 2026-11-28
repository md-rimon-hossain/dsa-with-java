public class MaxSubArraySum {
    // printing all possible sub arr from given arrays and sum of each sub arr then
    // get largest and smallest sum
    public static void printSubArrSum(int numbers[]) { // brute force approach O(n3)
        int currentSum = 0;
        int maxSubArrSum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                currentSum = 0;
                
                System.out.print("[");
                for (int k = i; k <= j; k++) {
                    currentSum = currentSum + numbers[k];

                    if (j > 0 && k < j) { // to avoid last comma
                        System.out.print(numbers[k] + ",");
                    } else {
                        System.out.print(numbers[k]);
                    }
                }
                System.out.print("] sum = " + currentSum + " ");

                if (currentSum > maxSubArrSum) {
                    maxSubArrSum = currentSum;
                }

                System.out.println();
            }
            System.out.println();
        }
        System.out.println("maxSum Sum All sub Array = " + maxSubArrSum);
    }

    public static void main(String[] args) {
        int numbers[] = { 2, -2, 6, -1, 3 };
        printSubArrSum(numbers);
    }
}
