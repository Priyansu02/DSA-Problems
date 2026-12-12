class Solution {
    public long maxProduct(int[] nums) {
       

        long l1=0,l2=0;

        for(int i:nums){
           long j = Math.abs((long)i);

            if (j > l1) {
                l2 = l1;
                l1 = j;
            }
            else if (j > l2) {
                l2 = j;
            }
        }
       
        long k = (long) Math.pow(10, 5);
        return l1*l2*k;
    }

    
}