class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int[] result= new int[2];
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         int sum= nums[i]+nums[j];
        //         if(sum==target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return result;

        // ===================
        int[] result= new int[2];
        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int com= target-nums[i];
            if(map.containsKey(com)){
                return new int[]{map.get(com),i};
            }else{
                map.put(nums[i],i);
            }
        }
       return result;
    }
}