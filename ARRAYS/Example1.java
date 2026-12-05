/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ARRAYS;

/**
 *
 * @author Muhammad Saleem
 */
public class Example1 {
    public static void main(String[] args) {
        double A[] = {25,14,12,74,28,74,98,84,15,24};
        double B[] = {87,11,10,81,67,94,74,82,15,87};
        double C[] = new double[10];
        
        for (int i = 0; i < C.length; i++) {
            if(A[i] > B[i]){
                C[i] = A[i] + B[i] / 100;
            }else{
                C[i] = B[i] + A[i] / 100;
            }
        }
        for (int i = 0; i < A.length; i++) {
            System.out.println(A[i]+"  "+B[i]+"  "+C[i]);
        }
        
        
        
    }
}
