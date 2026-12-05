/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package introduction;

/**
 *
 * @author Muhammad Saleem
 */
public class StudentMain {
    public static void main(String[] args) {
        Student st1 = new Student(1,"Ahmed",24,"CS");
        Student st2 = new Student(2, "Khan", 30, "AI");
        st1.display();
        st2.display();
        int ar[] = {1,2,3,4,5,6,7,78,8,9};
        st1.printArray(ar);
        
        st1.findFactorial(5);
    }
}
