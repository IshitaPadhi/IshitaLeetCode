// class Solution {//O(n klogk)
//     public List<List<String>> groupAnagrams(String[] strs) {
//          HashMap<String,List<String>> map=new HashMap<>();
//         //key=sorted string,value=original anagrams list
//         for(int i=0;i<strs.length;i++){
//             //current string ->convert to character array
//             char arr[]=strs[i].toCharArray();
//             Arrays.sort(arr);
//             //converting the sorted character array again to string 
//             String key=new String(arr);
//             //if sorted key doesn't exist 
//             if(!map.containsKey(key)){
//                 //we will create empty list for that key
//                 map.put(key,new ArrayList<>());
//             }
//             //we will extract the key and add the original string
//             map.get(key).add(strs[i]);
//         }
//         //all values of hashmap converted into list and returned
//         return new ArrayList<>(map.values());
//     }
// }
class Solution {
     public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(String s:strs){
            int count[]=new int[26];
            for(char c:s.toCharArray()){
                count[c-'a']++;
            }
            StringBuilder sb=new StringBuilder();
            for(int i:count){
                sb.append('#');
                sb.append(i);
            }
            String key=sb.toString();
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
     }
}