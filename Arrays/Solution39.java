package Arrays;

class Solution39 {

    // Function to find maximum sum
    public int maximumSum(int[] nums) {

        // Array to store largest number for each digit sum
        int[] arr = new int[100];

        int maxSum = -1;

        for (int num : nums) {

            int temp = num;
            int digitSum = 0;

            // Calculate digit sum
            while (temp > 0) {
                digitSum += temp % 10;
                temp /= 10;
            }

            // If same digit sum already exists
            if (arr[digitSum] != 0) {

                // Update maximum pair sum
                maxSum = Math.max(maxSum, arr[digitSum] + num);

                // Store larger number
                arr[digitSum] = Math.max(arr[digitSum], num);

            } else {

                // Store first number for this digit sum
                arr[digitSum] = num;
            }
        }

        return maxSum;
    }

    // Main method
    public static void main(String[] args) {

        Solution39 obj = new Solution39();

        int[] nums = {18, 43, 36, 13, 7};

        int result = obj.maximumSum(nums);

        System.out.println("Maximum Sum = " + result);
    }
}