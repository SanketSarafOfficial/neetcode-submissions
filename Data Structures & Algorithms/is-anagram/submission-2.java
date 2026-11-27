class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        // using hashMap

        HashMap<Character , Integer> hs1 = new HashMap<>();
        HashMap<Character , Integer> hs2 = new HashMap<>();

        for (char ch : s.toCharArray()){
            hs1.put(ch , hs1.getOrDefault(ch,0)+1);
        }

        for ( char ch : t.toCharArray()){
            hs2.put(ch , hs2.getOrDefault(ch , 0)+1);
        }


        return hs1.equals(hs2);

        




    }
}
