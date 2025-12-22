package ticket2;

public class PalindromeChecker {

    public static void main(String[] args) {
        String word = "level";

        System.out.println(isPalindrome(word));
    }
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}