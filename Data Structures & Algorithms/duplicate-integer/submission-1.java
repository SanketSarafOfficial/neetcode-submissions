class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer , Integer> hashMap = new HashMap<>();

        for(int ele : nums){
            int count = 0;

            if(hashMap.put(ele , count) == null){
                hashMap.put(ele , count);
            } else {
                hashMap.put(ele , ++count);
            }
        }

        Set<Map.Entry<Integer , Integer>> entrySet = hashMap.entrySet();

        Boolean value = entrySet.stream().anyMatch(ele -> ele.getValue() > 0);

        return value;

    }
}
