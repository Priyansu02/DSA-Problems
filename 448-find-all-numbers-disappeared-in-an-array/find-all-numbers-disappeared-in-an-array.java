class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> al= new ArrayList<>();

        int n = nums.length;
        int[] freq = new int[n + 1];

        for (int num : nums) {
            freq[num]++;
        }
        

        for(int i=1;i< freq.length;i++){
            if( freq[i]==0){
                al.add(i);
            }
        }

        

        return al;
    }
}