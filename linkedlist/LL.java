/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlist;

/**
 *
 * @author Muhammad Saleem
 */
public class LL {
    public class Node {
    int data;
    Node next;
    Node prev;

        public Node(int data) {
            this.data  = data;
            this.next = null;
            this.prev = null;
        }
    
    } // end of node class
    
    Node head = null;
    Node tail = null;
    
    public void addFirst(int data){
    Node newNode = new Node(data);
        
        if(head == null){
             head = newNode;
             tail = newNode;
        }else{
            newNode.next = head;
            head  = newNode;
        }
    }
    
    public void displayLL(){
    
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp = temp.next;
        }
        System.out.println("null");
                
    }
    
    public void addLast(int data){
    
        Node newNode = new Node(data);
        if(tail == null){
            head = newNode;
            tail = newNode;
            
        }else{
        
            tail.next = newNode;
            
            tail = newNode;
        }
        
        
    }
    
    public void addMiddle(int data)
    {
        Node newNode = new Node(data);
        if(head == null){
        
            head = newNode;
            tail = newNode;
        }else{
            Node temp = head;
            while((temp!=null)){
                if(temp.data==40){
                    newNode.next = temp.next;
                    temp.next = newNode;
                }
                temp = temp.next;
            }
        }
    
    }
    
    public void deleteFirst(){
        head = head.next;
    }
    
}
