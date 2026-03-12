public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "racecar";
        char[] chars = word.toCharArray();  // convert string to char array

        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        // two-pointer comparison
        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // display result
        if (isPalindrome) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is not a Palindrome");
        }

    }
}