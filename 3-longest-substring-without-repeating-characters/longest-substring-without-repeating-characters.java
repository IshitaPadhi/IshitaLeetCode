// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int n=s.length();
//         int maxlen=0;
//         for(int i=0;i<n;i++){
//             HashSet<Character> set=new HashSet<>();
//             for(int j=i;j<n;j++){
//                 char ch=s.charAt(j);
//                 //break if u find a duplicate
//                 if(set.contains(ch)){
//                     break;
//                 }
//                  // Unique character ko set mein add karo
//                 set.add(ch);
//                 maxlen=Math.max(maxlen,j-i+1);
//             }
//         }
//         return maxlen;
//     }
// }
class Solution{
     public int lengthOfLongestSubstring(String s){
        int n=s.length();
        int maxlen=0;
        int left=0;
        HashSet<Character>set=new HashSet<>();
        // Right pointer se window expand karenge
        for(int right=0;right<n;right++){
            char ch=s.charAt(right);
            //if we encounter a duplicate character we will shrink the window from the left
            while(set.contains(ch)){
                //we will remove the leftmost character
                set.remove(s.charAt(left));
                left++;
            }
            //if there are no duplicates then we keep adding characters
            set.add(ch);
            maxlen=Math.max(maxlen,right-left+1);

        }
        return maxlen;
     }
}