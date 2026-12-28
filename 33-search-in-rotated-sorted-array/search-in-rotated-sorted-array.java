class Solution {
    public int search(int[] nums, int target) {
        //TC is O(logn) everytime the search space reduces to half and SC isO(1)
        int start=0;
        int end=nums.length-1;
        while(start<=end){//binary search condition
        int mid=start+(end-start)/2;
        if(nums[mid]==target){
            return mid;
        }
        if(nums[start]<=nums[mid]){
            //to check if the left side of the array(from mid ) is sorted, if yes then we will check if target lies between start and mid
            if(nums[start]<=target && target<=nums[mid]){
                //search in the left side
                end=mid-1;
            }else{
                //search in the right side
                start=mid+1;
            }
        }else{
            //right side of the array is sorted 
            if(nums[mid]<=target && target<=nums[end]){
                //if target lies in the right side search there
                start=mid+1;
            }else{
                end=mid-1;//search in the left only
            }
        }

        }
        return -1;
    }
}