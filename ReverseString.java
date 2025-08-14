package string.practice.com.in;

public class ReverseString {
    public static void main(String[] args) {
        String string = "hello";
        StringBuilder stringBuilder = new StringBuilder(string);
        stringBuilder.reverse();
        System.out.println(stringBuilder);
//        StringBuilder sb = new StringBuilder(string);
//        sb.reverse();
//        System.out.println(sb); // Directly print reversed string

    }
}
