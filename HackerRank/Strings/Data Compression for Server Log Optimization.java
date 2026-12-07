import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
         String unique = "";
         for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (unique.indexOf(ch) == -1) {
                unique += ch;
          }
        }

        String reversed = "";
        for (int i = unique.length() - 1; i >= 0; i--) {
            reversed += unique.charAt(i);
        }

        System.out.println(reversed);
    }
}
