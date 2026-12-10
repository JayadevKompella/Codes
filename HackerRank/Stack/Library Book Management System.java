import java.io.*;
import java.util.*;

class Node {
    String data;
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node head = null;
        Node temp = null;

        for (int i = 0; i < n; i++) {
            String query = sc.next();

            if (query.equals("Push")) {
                String book = sc.next();
                Node newNode = new Node(book);
                if (head == null) {
                    temp = newNode;
                    head = newNode;
                } else {
                    newNode.next = head;
                    head = newNode;
                }
            } else if (query.equals("Pop")) {
                if (head == null) {
                    System.out.println("Stack Underflow");
                } else {
                    head = head.next;
                }
            } else if (query.equals("Top")) {
                if (head == null) {
                    System.out.println("Stack Underflow");
                } else {
                    System.out.println(head.data);
                }
            } else if (query.equals("IsEmpty")) {
                System.out.println(head == null);
                
            }else if (query.equals("Size")) {
                int count = 0;
                temp = head;
                while(temp!= null){
                    count++;
                    temp = temp.next;
                }
                System.out.print(count);
                System.out.println();
            }
        }
    }
}
