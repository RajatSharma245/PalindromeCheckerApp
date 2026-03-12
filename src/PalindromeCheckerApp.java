public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String text = "Madam Im Adam";

        // normalize string (remove spaces and convert to lowercase)
        text = text.replaceAll("\\s+", "").toLowerCase();

        String reversed = "";

        // reverse the string
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        // compare
        if (text.equals(reversed)) {
            System.out.println("It is a Palindrome");
        } else {
            System.out.println("It is not a Palindrome");
        }
    }
}