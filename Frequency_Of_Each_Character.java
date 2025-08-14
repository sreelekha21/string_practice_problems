package string.practice.com.in;

public class Frequency_Of_Each_Character {
    public static void main(String[] args) {
        String string ="hello";
        string = string + " "; // Add space to capture last word
        String word = "";
        String[] words = new String[20]; // assuming max 20 words
        int index = 0;

        // Manual split
        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            if (c != ' ') {
                word += c;
            } else {
                words[index] = word;
                index++;
                word = "";
            }
        }

        // Count frequency
        for (int i = 0; i < index; i++) {
            int count = 1;
            if (words[i] != null) {
                for (int j = i + 1; j < index; j++) {
                    if (words[i].equals(words[j])) {
                        count++;
                        words[j] = null;
                    }
                }
                System.out.println(words[i] + ": " + count);
            }
        }

    }
}
