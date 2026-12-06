import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0, second = 1;

        for (int i = 0; i < n; i++) {
            int next = first + second;
            first = second;
            second = next;
            
        }
        System.out.print(first);
    }
}
    
