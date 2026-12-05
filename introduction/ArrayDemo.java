/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package introduction;

/**
 *
 * @author Muhammad Saleem
 */
public class ArrayDemo {
    public static void main(String[] args) {
        int ar[] = {5,10,15,20,25,30,34,664,4654,1,2,3,4,5,5};
        for (int i = 0; i < ar.length; i++) {
            if(ar[i]%2==0
                    ){
                 System.out.print(ar[i]+",");
            }
           
        }
       
    }
   
}
