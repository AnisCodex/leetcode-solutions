
class Solution {
    public String reverseOnlyLetters(String s) {
        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            // Skip non-English letters from the left
            if (!Character.isLetter(arr[left])) {
                left++;
            }
            // Skip non-English letters from the right
            else if (!Character.isLetter(arr[right])) {
                right--;
            }
            // Swap English letters
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}
