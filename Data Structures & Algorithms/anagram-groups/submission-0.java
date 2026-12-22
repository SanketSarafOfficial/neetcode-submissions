class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<Map<Character , Integer> , List<String>> groups = new HashMap<>();

        for ( String words : strs ){
            Map<Character , Integer> freq = new HashMap<>();

            for ( char ch : words.toCharArray()){
                freq.put( ch , freq.getOrDefault( ch , 0) + 1);
            }

            groups.computeIfAbsent(freq , k -> new ArrayList<>()).add(words);
        }


        return new ArrayList<>(groups.values());

    
        
    }
}
