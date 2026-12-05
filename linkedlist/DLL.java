/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlist;

/**
 *
 * @author Muhammad Saleem
 */
public class DLL {
    class Node{
        
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
        
    }  // end of node class
    
    Node head = null;
    public void add(int data){
    
        Node nn = new Node(data);
        if(head == null){
            head = nn;
            return;
        }
        
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = nn;
        nn.prev = temp;
        
    }
    
    public void displayDLL(){
    
        Node temp = head;
        System.out.print("null|");
        while(temp!=null){
            System.out.print(temp.data+"<-->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
    
}
