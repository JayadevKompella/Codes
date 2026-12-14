class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class Solution{
    public static Node buildTree(int[] arr,int i,int n){
        Node root=null;
        if(i<n){
            root=new Node(arr[i]);
            root.left=buildTree(arr,2*i+1,n);
            root.right=buildTree(arr,2*i+2,n);
        }
        return root;
    }
    public static boolean isValidBST(Node root,int min,int max){
        if(root==null){
            return true;
        }
        if(root.data<=min||root.data>=max){
            return false;
        }
        return isValidBST(root.left,min,root.data)&&isValidBST(root.right,root.data,max);
    }
    public static void main(String[] args){
        java.util.Scanner sc=new java.util.Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Node root=buildTree(arr,0,n);
        if(isValidBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE)){
            System.out.println("The book collection is a valid binary search tree.");
        }else{
            System.out.println("The book collection is NOT a valid binary search tree.");
        }
    }
}
