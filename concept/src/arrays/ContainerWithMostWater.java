package arrays;

// input [1, 8, 6, 2, 9, 4]
// output 24 -> length * width = 8 * 3

// Optimized approach when position of element is matter like here width so need to used two side pointer approach

public class ContainerWithMostWater {

    public static int findMaxArea(int[] height){
        //Time: O(N^2) Space: O(1)
        int maxArea = 0;
        for(int i = 0; i < height.length; i++){
            for(int j = i + 1; j < height.length; j++){
                int area = Math.min(height[i], height[j]) * (j - i);
                maxArea = Math.max(area, maxArea);
            }

        }
        return maxArea;
    }


    public static int findMaxArea1(int[] height){
        int a = 0 , b = height.length - 1;
        int maxArea = 0;
        while(a<b){
            int minHeight = Math.min(height[a], height[b]);
            int area = minHeight * (b-a);
            maxArea = Math.max(area, maxArea);
            if(height[a] <= height[b]){
                a++;
            }else {
                b--;
            }
        }
        return maxArea;
    }



    public static void main(String[] args) {
        int [] height = {1, 8, 6, 2, 9, 4};
        System.out.println(findMaxArea(height));
        System.out.println(findMaxArea1(height));
    }
}
