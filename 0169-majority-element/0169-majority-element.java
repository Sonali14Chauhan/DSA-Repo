class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count =0;
        int var = 0;
        for(int i=0; i<nums.length; i++){
            if(count == 0 ){
                var = nums[i];
                count = 1;
            }
            else if(var == nums[i]) {
                count++;
            } else {
                count--;
            }
        }

        int cnt =0;
        for(int i=0; i<n; i++){
            if(var == nums[i]){
                cnt++;
            }
        }
        if(cnt >= n/2) return var;
        return -1;
    }
}