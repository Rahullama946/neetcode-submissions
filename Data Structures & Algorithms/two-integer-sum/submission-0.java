class Solution {
    public int[] twoSum(int[] nums, int target) {
        // optimize approach with two pointers
        // int[] sortedArr= nums;
        // Arrays.sort(sortedArr);
        // int i=0;int j = sortedArr.length-1;
        // int sum =0;
        // while(i<j){
        //     sum = sortedArr[i]+sortedArr[j];
        //     if(sum>target){
        //         j--;
        //     }else if (sum<target){
        //         i++;
        //     }
        // }
        // return new int[]{i,j};
        
        // Bruteforce approach

        for (int i = 0; i < nums.length - 1; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            int sum = nums[i] + nums[j];

            if (sum == target) {
                return new int[]{i, j};
            }
        }
    }
    return new int[2];



    }
}
