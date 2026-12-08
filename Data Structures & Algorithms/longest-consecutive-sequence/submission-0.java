class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> elements = new HashSet();
       for (int num:nums){
                elements.add(num); // adding all elements int to the set. Order does not matter.
       }
       int longest = 0;

       for(int element:elements){
            
            if(!elements.contains(element - 1)){

              int length = 1;

              while(elements.contains(element + length)){
                length++;
              }
              longest = Math.max(longest, length);

            }
       }
       return longest; 
    }
}
