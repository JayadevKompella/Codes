import java.io.*;
import java.util.*;

class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Solution {

    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public static void inorder(Node root, ArrayList<Integer> list) {
        if (root == null) {
            return;
        }
        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            root = insert(root, m);
        }
        int k = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);
        if (k >= 1 && k <= list.size()) {
            System.out.println(list.get(k - 1));
        } else {
            System.out.println("k is out of range");
        }
    }
}
