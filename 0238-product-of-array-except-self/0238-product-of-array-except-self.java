//brute
// class Solution {
//     public int[] productExceptSelf(int[] nums) {
//         int n = nums.length;
//         int[] res = new int[n];
//         for(int i = 0; i < n; ++i) {
//             int prod = 1;
//             for(int j = 0; j < n; ++j) {
//                 if(j != i) {
//                     prod *= nums[j];
//                 }
//                 res[i] = prod;
//             }
//         }
//         return res;
//     }
// }

//Better 
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zeroCount = 0;
        int prod = 1;
        for(int num : nums) {
            if(num == 0) {
                zeroCount++;
            } else {
                prod *= num;
            }
        }
        if(zeroCount > 1) {
            return new int[nums.length];
        }
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; ++i) {
            if(zeroCount > 0) {
                res[i] = (nums[i] == 0) ? prod : 0;
            } else {
                res[i] = prod / nums[i];
            }
        }
        return res;
    }
}