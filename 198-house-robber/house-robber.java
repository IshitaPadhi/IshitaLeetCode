// class Solution {
//     public int rob(int[] nums) {
//         int n=nums.length;
//         if(n==1){
//             return nums[0]; //if size of array is 1 that is ,there is only one house we return that
//         }
//         int dp[]=new int[n];
//         dp[0]=nums[0]; //first element of the dp array is the first house itself ,we accept it as a choice
//         dp[1]=Math.max(nums[0],nums[1]);//since adj houses cannot be selected ,we choose the max of first and second house
//         for(int i=2;i<nums.length;i++){
//             dp[i]=Math.max(dp[i-1],dp[i-2]+nums[i]); //either we select or reject 
//             //	dp[i-1]	Current house ko rob nahi karenge
//             //	dp[i-2] + nums[i]	Current house rob karenge, adjacent house skip karenge
//         }
//         return dp[n-1];
//     }
// }
 class Solution {//O(n) is tc and we optimised the space complexity by using only 2 variables o(1)
 public int rob(int[] nums) {
    int var1=0; //dp[i-1]
    int var2=0; //dp[i-2]
    for(int i=0;i<nums.length;i++){
          // Pick ya skip mein se maximum choose karo
        int current=Math.max(var1,var2+nums[i]);
    var2=var1;
    var1=current;
    }

    return var1;
 }
 }