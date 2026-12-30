class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;
        char ans = letters[0]; // wrap-around fallback

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (letters[mid] > target) {
                ans = letters[mid];
                right = mid - 1; // look for a smaller valid letter on the left
            } else {
                left = mid + 1;  // letters[mid] <= target, must move right
            }
        }

        return ans;
    }
}
