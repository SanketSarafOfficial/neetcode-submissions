class Solution {
    public int[] getConcatenation(int[] nums) {

        int ansLength = nums.length;

        int [] ans = new int [2 * ansLength];

        // i + nums.Length --> represents the next array index after last index

        for ( int i = 0 ; i <= nums.length - 1 ; i++){
            ans[i] = nums[i];
            ans[i + ansLength] = nums[i];
        }

        return ans;

        
        
    }
}