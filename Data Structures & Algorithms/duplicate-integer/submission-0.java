class Solution {
    public boolean hasDuplicate(int[] nums) {
        // for(int i=0;i<nums.length-1;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         if(nums[i]== nums[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;

        Set seen= new HashSet<>();
        for(int num :  nums){
            if(!seen.add(num)){
                return true;
            }
        }
        return false;
    }
}