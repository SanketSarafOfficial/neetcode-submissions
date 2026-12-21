class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for ( int num : nums){
            pq.offer(num);

            if(pq.size() > k) {
                // remove the elements
                // toh k taak pahuch ke remove hoga elements
                // last mein k taak milega elements
                pq.poll();
            }
        }

        return pq.peek(); // smallest remove hua , abb largest bacha hua hai
       

    }
}

