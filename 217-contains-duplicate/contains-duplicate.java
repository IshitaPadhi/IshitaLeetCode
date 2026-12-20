// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         for(int i=0;i<nums.length;i++){
//             for(int j=i+1;j<nums.length;j++){
//                 if(nums[i]==nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
// }
// class Solution { //sorting (better approach)-O(logn) and O(1) sc
//     public boolean containsDuplicate(int[] nums) {
//     Arrays.sort(nums);
//     for(int i=0;i<nums.length-1;i++){
//         if(nums[i]==nums[i+1]){
//             return true;
//         }
//     }
//     return false;
//     }
// }
class Solution { //O(n) is Tc and O(n) is SC
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                return true;
            }
            map.put(nums[i],i);
        }
        return false;

    }
} 
