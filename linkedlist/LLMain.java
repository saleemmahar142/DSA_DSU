/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlist;

/**
 *
 * @author Muhammad Saleem
 */
public class LLMain {
    public static void main(String[] args) {
        LL list = new LL();
////        list.addFirst(10);
////        list.addFirst(20);
////        list.addFirst(30);
////        list.addFirst(40);
//        list.displayLL();
//        list.addLast(50);
//        list.addLast(60);
//        System.out.println("after node in the last");
//        list.displayLL();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);
        list.addLast(60);
        list.displayLL();
        list.addMiddle(70);
        list.displayLL();
        System.out.println("after deleting first node");
        list.deleteFirst();
        list.displayLL();
        
    }
}
