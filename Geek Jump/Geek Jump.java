class Solution {
    static int helper(int n,int[] arr,int[] height){
        if(n==0)
            return 0;
        if(arr[n] != -1)
            return arr[n];
        // if(n == 1)
        //     return height[1]-height[0];
        
        int left = helper(n-1,arr,height) + Math.abs(height[n] - height[n-1]);
        int right = Integer.MAX_VALUE;
        if(n>1){
             right = helper(n-2,arr,height) + Math.abs(height[n] - height[n-2]);
        }
        return arr[n] = Math.min(left,right);
    }
    int minCost(int[] height) {
        int n = height.length;
        int[] arr = new int[n+1];
        Arrays.fill(arr,-1);
        return helper(n-1,arr,height);
    }
}