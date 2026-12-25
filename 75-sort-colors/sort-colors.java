// class Solution {
//     public void sortColors(int[] nums) {
//         int count0s=0,count1s=0,count2s=0;
//       for(int i=0;i<nums.length;i++){
//         if(nums[i]==0){
//             count0s++;
//         }else if(nums[i]==1){
//             count1s++;
//         }else{
//             count2s++;
//         }
//       }
//       int idx=0;
//       for(int i=0;i<count0s;i++){
//         nums[idx++]=0;
//       }
//        for(int i=0;i<count1s;i++){
//         nums[idx++]=1;
//       }
//         for(int i=0;i<count2s;i++){
//         nums[idx++]=2;
//       }
//     }
// }
class Solution{
    public void swap(int nums[],int n1,int n2){
        int temp=nums[n1];
        nums[n1]=nums[n2];
        nums[n2]=temp;
    }
    public void sortColors(int[] nums){//O(n) is the TC
        int n=nums.length;
        int low=0;
        int mid=0;
        int high=n-1;
        while(mid<=high){
            if(nums[mid]==0){
             swap(nums,low,mid);
             low++;
             mid++;
            }else if(nums[mid]==1){
             mid++;
            }else{//2
             swap(nums,high,mid);
             high--;
            }
        }
    }
}