class Solution {
    public boolean search(int[] nums, int target) {
        int start=0;
        int end=nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return true;
            }
            //With duplicates, we may encounter a situation where the start, middle and end elements are equal, making it impossible to determine which half is sorted using these comparisons. Since I have already checked that the middle element is not the target, I can safely shrink both boundaries and continue with binary search. The worst-case time complexity becomes O(n) because duplicates may prevent us from eliminating half of the search space.
            if(nums[mid]==nums[start] && nums[mid]==nums[end]){
                start++;
                end--;
                continue;
            }
            if(nums[start]<=nums[mid]){
                if(nums[start]<=target && target<=nums[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }

            }else{
                if(nums[mid]<=target && target<=nums[end]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }

        return false;
    }
}