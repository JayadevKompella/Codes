import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        String s = sc.next().toLowerCase();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) - 'a' == i) {
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
    }
