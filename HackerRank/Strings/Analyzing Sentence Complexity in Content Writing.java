import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         String str = sc.nextLine();
         
        String[] words = str.trim().split("\\s+");
        int hardCount = 0;
        int easyCount = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int v = 0;
            int c = 0;
            int consec = 0;
            boolean cthree = false;

            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    v++;
                    consec = 0;
                } else {
                    c++;
                    consec++;

                    if (consec >= 3) {
                        cthree = true;
                    }
                }
            }
            if (c > v || cthree) {
                hardCount++;
            } else {
                easyCount++;
            }
        }
           int difficulty = (5 * hardCount) - (2 * easyCount);
        System.out.println(difficulty);
    }
}
    
    
