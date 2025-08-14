package string.practice.com.in;

public class Count_Vowels_Consonants {
    public static void main(String[] args) {
        String string="Java";
     string = string.toLowerCase();
        int vowels = 0, consonants = 0;
        for (char ch : string.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') { // Only letters
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}
