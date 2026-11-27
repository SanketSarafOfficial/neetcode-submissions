class Solution {
    public boolean hasDuplicate(int[] nums) {
        // using HashMap 

        HashMap<Integer , Integer> hashMap = new HashMap<>();

        for ( int num : nums){
            if(hashMap.containsKey(num)){
                return true;
            }

            hashMap.put(num, 1);
        }
        return false;
        
    }
}