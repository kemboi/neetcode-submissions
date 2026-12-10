class Solution {
    public int lengthOfLongestSubstring(String s) {
    //   int l =0;
    //   int res =0;
    //   Set<Character> charSet = new HashSet<>();
    //   for (int r = 0; r < s.length(); r++){
    //     while(charSet.contains(s.charAt(r))){
    //         charSet.remove(s.charAt(l));
    //         l++;
    //     }
    //     charSet.add(s.charAt(r));
    //     res = Math.max(res, r - l + 1);
    //   }
    //    return res;  

    Map<Character, Integer> lastSeen = new HashMap<>();

    int l = 0;

    int res = 0;
    for (int r = 0; r < s.length(); r++){
        char current = s.charAt(r);
        if(lastSeen.containsKey(current)){
            l = Math.max(l, lastSeen.get(current) + 1);
        }
        lastSeen.put(current, r);

        res = Math.max(res , r - l + 1);
    }
    return res;
    }
   
}
