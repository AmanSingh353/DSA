class Solution {
    public int removeDuplicates(int[] nums) {

        int j = 0;
        int i = 1;
        int count = 1;
        int result = 1;

        if (nums.length == 0) {
            return 0;
        }

        while (i < nums.length) {

            if ((nums[i] == nums[i - 1]) && count < 2) {
                nums[j + 1] = nums[i];
                i++;
                count++;
                j++;
                result++;
                continue;
            }
            if(count == 2 && (nums[i] == nums[i - 1])){
                i++;
                continue;
            }

            if (nums[i] != nums[i - 1]) {
                count = 1;
            }

            nums[j + 1] = nums[i];
            i++;
            j++;
            result++;
            
        }
        return result;
    }
}