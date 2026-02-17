public class PalidromeCheckerApp {
    /**
     * This is a java palindrome checker .hardcoded string
     *
     * @param args
     * @Version 2.0
     */

    public static void main(String[] args) {
        //hardcoded string
        String input = "madam";
        boolean isPalindrome = true;

        for (int i = 0; i < input.length() / 2; i++) {
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Is it palindrome?" + isPalindrome);
    }
}