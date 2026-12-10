import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        int[] stack = new int[100]; 
        int top = -1; 
        
        for (int i = 0; i < n; i++) {
            String query = sc.next();
            
            if (query.equals("Push")) {
                int x = sc.nextInt();
                if(top==99){
                    System.out.println("Stack Overflow");
                }
                else{
                top = top + 1;    
                stack[top] = x;
                } 
            } 
            else if (query.equals("Pop")) {
                if (top == -1) {
                    System.out.println("Stack Underflow");
                } else {
                    top = top - 1;
                }
            } 
            else if (query.equals("Top")) {
                if (top == -1) {
                    System.out.println("Stack Underflow");
                } else {
                    System.out.println(stack[top]);
                }
            } 
            else if (query.equals("IsEmpty")) {
                if (top == -1) {
                    System.out.println("true");
                } else {
                    System.out.println("false");
                }
            } 
            else if (query.equals("Size")) {
                System.out.println(top + 1);
            }
        }
        
        sc.close();
    }
}
