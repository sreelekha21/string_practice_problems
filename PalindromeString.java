package string.practice.com.in;

public class PalindromeString {
    public static void main(String[] args) {
        String string = "madam";
        String reversed = new StringBuilder(string).reverse().toString();

        if (string.equals(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
