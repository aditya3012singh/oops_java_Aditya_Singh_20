import java.util.*;

public class something {
    public static void main(String[] args) {
        String s = "abciiidef";
        int k = 3;

        int count = 0;
        // count vowels in first window
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) count++;
        }

        int maxVowel = count;

        // slide the window
        for (int i = k; i < s.length(); i++) {
            // remove the leftmost char
            if (isVowel(s.charAt(i - k))) count--;
            // add the new rightmost char
            if (isVowel(s.charAt(i))) count++;

            maxVowel = Math.max(maxVowel, count);
        }

        System.out.println(maxVowel);
    }

    private static boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
