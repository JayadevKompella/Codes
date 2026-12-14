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

    static Node lca(Node root, int p, int q){
        if(root == null){
            return null;
        }
        if(p < root.data && q < root.data){
            return lca(root.left, p, q);
        }
        if(p > root.data && q > root.data){
            return lca(root.right, p, q);
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        for(int i=0;i<n;i++){
            int m = sc.nextInt();
            root = insert(root,m);
        }
        int p = sc.nextInt();
        int q = sc.nextInt();
        Node ans = lca(root, p, q);
        if(ans != null){
            System.out.println(ans.data);
        }
    }
}
