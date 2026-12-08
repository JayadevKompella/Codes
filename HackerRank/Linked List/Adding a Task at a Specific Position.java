import java.io.*;
import java.util.*;

class Node{
int data;
Node next;
Node(int d){data=d;}
}
public class Main{
public static void main(String[] args){
java.util.Scanner s=new java.util.Scanner(System.in);
int n=s.nextInt();
Node head=null,tail=null;
for(int i=0;i<n;i++){
Node newNode=new Node(s.nextInt());
if(head==null){head=tail=newNode;}
else{tail.next=newNode;tail=newNode;}
}
int p=s.nextInt();
int m=s.nextInt();
if(p<1||p>n+1){
System.out.println("Position out of range");
return;
}
Node newNode=new Node(m);
if(p==1){
newNode.next=head;
head=newNode;
}else{
Node temp=head;
for(int i=1;i<p-1;i++){temp=temp.next;}
newNode.next=temp.next;
temp.next=newNode;
}
Node curr=head;
while(curr!=null){
System.out.print(curr.data+(curr.next!=null?" ":""));
curr=curr.next;
}
}
}
