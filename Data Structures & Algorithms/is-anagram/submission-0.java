class Solution {
    public boolean isAnagram(String s, String t) {

   List<Integer> s1 =  s.chars().boxed().sorted().toList();
   List<Integer> s2 = t.chars().boxed().sorted().toList();

   return s1.equals(s2);



    }
}
