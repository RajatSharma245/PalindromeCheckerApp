public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "level";
        String reverse = "";

        // reverse the string using loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }

        // compare original and reversed string
        if (word.equals(reverse)) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is not a Palindrome");
        }

    }
}