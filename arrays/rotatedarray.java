//There is an integer array nums sorted in ascending order (with distinct values)
// .Prior to being passed to your function, nums is possibly rotated at an unknown 
// pivot  index k (1  <=  k  <  nums.length)  such  that  the  resulting  array 
//  is [nums[k], nums[k+1],   ...,   nums[n-1], nums[0],   nums[1],   ...,   nums[k-1]] (0-indexed).  
//  For   example, [0,1,2,4,5,6,7] might        be        rotated        at        pivot        index 3
//    and become [4,5,6,7,0,1,2].Given the array nums after the possible rotation and an integer target,
//  returnthe index oftarget if it is in nums, or -1   if it is not in nums.You must write an algorithm with
//  O(log n) runtime complexity.public class rotatedarray {
    

/* LEETCODE 33 */


class rotatedarray{
    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Target found
            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[left] <= nums[mid]) {

                // Target lies in the sorted left half
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } 
                else {
                    left = mid + 1;
                }

            } 
            // Right half is sorted
            else {

                // Target lies in the sorted right half
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } 
                else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}
    