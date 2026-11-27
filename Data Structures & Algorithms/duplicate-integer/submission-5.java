class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashMap<Integer,Integer> hs = new HashMap<>();

        for ( int num : nums){
            if(hs.containsKey(num)){
                return true;
            }
            hs.put(num , 1);
        }

        return false;
        
    }
}