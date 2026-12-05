/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package introduction;

/**
 *
 * @author Muhammad Saleem
 */
public class Student {
    int rollNo;
    String name;
    int age;
    String dpt;

    public Student(int rollNo, String name, int age, String dpt) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.dpt = dpt;
    }
    
    public void display(){
    
        System.out.println("Roll NO.    "+rollNo);
        System.out.println("Name.    "+name);
        System.out.println("Age.    "+age);
        System.out.println("Department    "+dpt);
    }
    
    public void printArray(int ar[]){
    
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i]+",");
        }
    }
    
    public void findFactorial(int n){
        int sum=1;
       
        for (int i = 1; i <=n ; i++) {
            sum = sum *i;
        }
         System.out.println("");       
        System.out.print("factorial of "+n+" is:    "+sum);
    }
}
