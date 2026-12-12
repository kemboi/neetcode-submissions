class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> groups = new HashMap<>();

        for(String word: strs){
            char[] chars = word.toCharArray(); // convert into array
            Arrays.sort(chars); // sort
            String key = new String(chars); // key to put into map
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);


        }
        return new ArrayList<>(groups.values());
        
    }
}
