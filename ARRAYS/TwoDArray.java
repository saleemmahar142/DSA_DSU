/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ARRAYS;

/**
 *
 * @author Muhammad Saleem
 */
public class TwoDArray {
    public static void main(String[] args) {
        int ar[][] = {{57,74,11},{10,14,87},{47,48,98}};
        int sum=0;
        for(int i[]:ar){
            for (int j:i) {
                System.out.print(j+" ");
                sum = sum + j;
            }
            System.out.println("");
        }
        System.out.println("sum is: "+sum);
        int key = 98;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(key == ar[i][j])
                    System.out.println("Item found on idex: "+i+","+j);
            }
            System.out.println("");
        }
        
    }
            
}
