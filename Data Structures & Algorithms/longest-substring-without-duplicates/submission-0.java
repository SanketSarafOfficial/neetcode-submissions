class Solution {
    public int lengthOfLongestSubstring(String s) {

        // Sliding window approach using 2 pointers
        // right will expand
        // left will shrink 

        HashSet<Character> hashSet = new HashSet<>();

        int left = 0 ;

        int maxLength = 0 ;

        for ( int right = 0 ; right <= s.length() - 1 ; right++){
            char ch = s.charAt(right);

            while ( hashSet.contains(ch) ){
                // shrink the left side --> remove element from left and move ahead

                hashSet.remove(s.charAt(left)); //emove element from left
                left++; //move ahead
                
            }

            hashSet.add(ch);

            maxLength = Math.max(maxLength , right - left + 1);
        }

        return maxLength;




    }
}
