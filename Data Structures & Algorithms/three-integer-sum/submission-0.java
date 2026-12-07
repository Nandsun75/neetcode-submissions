class Solution {
    public List<List<Integer>> threeSum(int[] nums) {


        Arrays.sort(nums);

        Set<List<Integer>> ans = new HashSet<>();
        int currReq;
        for( int i = 0; i< nums.length; i++ ){

            currReq = -1*nums[i];
            for( int j = i+1, k = nums.length - 1; j<k;){

                if(nums[j] + nums[k] == currReq){

                    ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;

                } else if( nums[j] + nums[k] > currReq) {
                    k--;
                } else{
                    j++;
                }
            }
        }

        return new ArrayList<>(ans);
        
    }
}
