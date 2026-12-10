class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()) return false;
        Map<Character,Integer> str1 = new HashMap<>();
        Map<Character,Integer> str2 = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            if(str1.containsKey(s.charAt(i))){
                str1.put(s.charAt(i),str1.get(s.charAt(i))+ 1);
            }
            else{
                str1.put(s.charAt(i), 1);
            }
        }
         for(int i = 0; i<t.length(); i++){
            if(str2.containsKey(t.charAt(i))){
                str2.put(t.charAt(i),str2.get(t.charAt(i))+ 1);
            }
            else{
                str2.put(t.charAt(i), 1);
            }
        }
        return str1.equals(str2);

    }
}
