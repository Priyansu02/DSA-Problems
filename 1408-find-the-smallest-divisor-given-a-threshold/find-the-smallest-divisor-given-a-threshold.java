class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
       
       int left=1;
       int right=0;

       for(int num:nums){
        right=Math.max(num,right);
       }

       int answer=0;
      while(left <= right){
        int ans=0;

        int mid=left+(right-left)/2;

        for(int i=0;i< nums.length;i++){
            ans += Math.ceil((double)nums[i]/mid);
        }

        if(ans <= threshold){
            right=mid-1;

            answer=mid;
        }else{
            left= mid+1;
        }
      }

      return answer;

    }
}

 
