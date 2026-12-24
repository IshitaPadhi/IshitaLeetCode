// class Solution {//TC is O(2^n) and SC is(2^n*m*n) n is string len and m is dictionary size

//     public boolean wordBreak(String s, List<String> wordDict) {
//         return solve(s,wordDict,0);
//     }
//      public boolean solve(String s, List<String> wordDict, int start){
//         if(start==s.length()){
//             return true;
//         }
//         for(int end=start+1;end<=s.length();end++){
//             String sub=s.substring(start,end);
        
//          // Check if substring exists in dictionary
//          if(wordDict.contains(sub)){
//             if(solve(s,wordDict,end)){
//                 return true;
//             }
//          }
//      }
//      return false;
//      }
// }
//i - Current substring ka ending point (exclusive).
//j=.possible parition point 
// class Solution{//O(n^3) is TC and SC is O(n+m) n3 as inner loop outer loop and then there is another n time complexity for substring creation and hash calc 
//      public boolean wordBreak(String s, List<String> wordDict){
//         HashSet<String>wordset=new HashSet<>(wordDict);
//         int n=s.length();
//         boolean dp[]=new boolean[n+1];
//         dp[0]=true; //for empty string it is true
//         for(int i=1;i<=n;i++){
//             for(int j=0;j<i;j++){
//                 //dp[j] → Kya pehle ke characters already valid hain?
//                 //if the remaining substring in the dictionary present
//                 if(dp[j] && wordset.contains(s.substring(j,i))){
//                     dp[i]=true;
//                     break;
//                 }
//             }
//         }
//         return dp[n];

//      }
// }
class Solution{//O(n^2) is TC n sc is o(n) 
    public boolean wordBreak(String s, List<String> wordDict){
        HashSet<String>wordset=new HashSet<>(wordDict);
        int maxlen=0;
        for(String word:wordDict){
            maxlen=Math.max(maxlen,word.length());
        }
        int n=s.length();
        boolean dp[]=new boolean[n+1];
        dp[0]=true;
        for(int i=1;i<=n;i++){
            for(int j=i-1;j>=Math.max(0,i-maxlen);j--){
                if(dp[j]&& wordset.contains(s.substring(j,i))){
                    dp[i]=true;
                    break;
                }
            }
        }

        return dp[n];
    }
}