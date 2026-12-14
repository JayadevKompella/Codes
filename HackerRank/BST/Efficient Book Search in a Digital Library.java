import java.io.*;
import java.util.*;

class Node {
    int data;
    Node left, right;
    Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Solution {

    static Node insert(Node root,int data){
        if(root==null){
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    static Node search(Node root, int val){
        if(root == null || root.data == val){
            return root;
        }
        if(val < root.data){
            return search(root.left, val);
        }
        return search(root.right, val);
    }

    static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        for(int i=0;i<n;i++){
            int m = sc.nextInt();
            root = insert(root,m);
        }
        int val = sc.nextInt();
        Node found = search(root, val);
        if(found != null){
            System.out.println("Book found! Subtree rooted at " + val + ":");
            inorder(found);
        } else {
            System.out.println("Book not found");
        }
    }
}
