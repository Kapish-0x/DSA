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
// class Solution {
//     public int[] productExceptSelf(int[] nums) {
//         int zeroCount = 0;
//         int prod = 1;
//         for(int num : nums) {
//             if(num == 0) {
//                 zeroCount++;
//             } else {
//                 prod *= num;
//             }
//         }
//         if(zeroCount > 1) {
//             return new int[nums.length];
//         }
//         int[] res = new int[nums.length];
//         for(int i = 0; i < nums.length; ++i) {
//             if(zeroCount > 0) {
//                 res[i] = (nums[i] == 0) ? prod : 0;
//             } else {
//                 res[i] = prod / nums[i];
//             }
//         }
//         return res;
//     }
// }

//prefix and suffix
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int[] pre = new int[n];
        int[] suff = new int[n];
        pre[0] = 1;
        suff[n - 1] = 1;
        for(int i = 1; i < n; ++i) {
            pre[i] = pre[i-1] * nums[i-1];
        }
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = nums[i + 1] * suff[i + 1];
        }
        for (int i = 0; i < n; i++) {
            res[i] = pre[i] * suff[i];
        }
        return res;
    }
}