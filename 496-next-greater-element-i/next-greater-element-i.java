class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st=new Stack<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        int res2[]=new int[nums1.length];
        for(int i=nums2.length-1;i>=0;i--){
            //jab tak stack isn't empty and it's top is smaller than the element in array pop it
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }
            if(st.isEmpty()){
                map.put(nums2[i],-1);
            }else{
                map.put(nums2[i],st.peek());
            }
            st.push(nums2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            res2[i]=map.get(nums1[i]);
        
        }
       
        return res2;
    }
}