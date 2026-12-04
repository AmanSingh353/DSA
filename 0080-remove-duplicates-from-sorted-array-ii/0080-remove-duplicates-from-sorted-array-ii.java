class Solution {
    public int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int j = 0;
        int i = 1;
        int count = 1;


        while (i < nums.length) {

            if ((nums[i] == nums[i - 1])) {
                count++;
            }
            else {
                count = 1;
            }

            if (count <= 2) {
                nums[j + 1] = nums[i];
                j++;
            }
            i++;
        }
        return j+1;
    }
}