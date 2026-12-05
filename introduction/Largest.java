/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package introduction;

/**
 *
 * @author Muhammad Saleem
 */
public class Largest {
    public static void main(String[] args) {
        int min;
        int ar[]={24,4,7,1,6,3,73,10,2,45};
        min = ar[0];
        for (int i = 0; i < ar.length; i++) {
            if(min > ar[i]){
                min = ar[i];
            }
        }
        
        System.out.println("minumum value:  "+min);
    }
}
