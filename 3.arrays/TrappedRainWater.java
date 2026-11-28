class TrappedRainWater {

    public static int trappedRainWater(int[] height){
        int heightLength = height.length;

        // calculate left max boundary - array
        int leftMaxBoundary[] = new int[heightLength];
        leftMaxBoundary[0] = height[0];
        for(int i = 1; i < heightLength; i++){
            leftMaxBoundary[i] = Math.max(height[i], leftMaxBoundary[i-1]);
        }

        // calculate left max boundary - array
        int rightMaxBoundary[] = new int[heightLength];
        rightMaxBoundary[heightLength - 1] = height[heightLength - 1];
        for(int i = heightLength - 2; i >= 0; i--){
            rightMaxBoundary[i] = Math.max(height[i], rightMaxBoundary[i + 1]);
        }
        
        int trappedWater = 0;
        int waterLevel = 0;
        //loop through the height array and calculate trapped water at each index
        for(int i = 0 ; i < heightLength; i++){
            // water level = min(leftMaxBoundary[i], rightMaxBoundary[i])
            waterLevel = Math.min(leftMaxBoundary[i], rightMaxBoundary[i]);
            
            // trapped water = water level - height[i]
            trappedWater += waterLevel - height[i];
        }

        return trappedWater;
    }

    public static void main(String[] args) {
        int height[] = { 4, 2, 0, 6, 3, 2, 5 };
        System.out.println("Trapped Rain Water: " + trappedRainWater(height)); // Time Complexity = O(n) and Space Complexity = O(n)
    }
}