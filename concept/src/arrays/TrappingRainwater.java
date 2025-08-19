package arrays;

// input: 0, 1, 0, 2, 1, 0, 3, 1, 0,1, 2
// output: 8


public class TrappingRainwater {

    public static int findTotalWater(int[] height){
        int totalWater = 0;
        for(int i = 0; i < height.length; i++){
            int left = i, right = i , maxLeft = 0, maxRight = 0, curretWater = 0;
            while(left >= 0){
                maxLeft = Math.max(maxLeft, height[left]);
                left--;
            }
            while(right < height.length){
                maxRight = Math.max(maxRight, height[right]);
                right++;
            }
            curretWater = Math.min(maxLeft, maxRight) - height[i];

            if(curretWater >0){
                totalWater += curretWater;
            }
        }
        return totalWater;

    }


    public static int findTotalWater1(int[] height){
        int left = 0 , right = height.length - 1, leftMax = 0, rightMax = 0, total = 0;
        while(left < right){
            if(height[left] <= height[right]){
                if(height[left] >= leftMax) {
                    leftMax = height[left];
                }else{
                    total += leftMax - height[left];
                }
                left++;
            }else {
                if(height[right] >= rightMax) {
                    rightMax = height[right];
                }else{
                    total += rightMax - height[right];
                }
                right--;
            }
        }


        return total;

    }



    public static void main(String[] args) {
        int[] height={0, 1, 0, 2, 1, 0, 3, 1, 0,1, 2};
        System.out.println(findTotalWater(height));
        System.out.println(findTotalWater1(height));
    }
}
