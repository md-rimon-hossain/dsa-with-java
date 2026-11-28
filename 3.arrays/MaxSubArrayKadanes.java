public class MaxSubArrayKadanes {
    // This time we calculate max sub array sum using Kadane's algorithm this approach is better than prefix sum approach. This code time complexity is n that means O(n). But space complexity is O(1)
    public static void maxSubArrSumKadaneWay(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for(int i = 0; i < arr.length; i++){
            currentSum = currentSum + arr[i];

            if(currentSum > maxSum){
                maxSum = currentSum;
            }

            if(currentSum < 0){
                currentSum = 0;
            }
        }


        System.out.println("Maximum sum of the sub array is: " + maxSum);
    }

    public static void main(String[] args) {
        int numbers[] = { -2,-3, 4, -1, -2, 1, 5, -3 };
        maxSubArrSumKadaneWay(numbers);
    }
}
