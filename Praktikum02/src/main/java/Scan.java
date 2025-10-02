/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum02;
import java.util.Scanner;
/**
 *
 * @author Hype G12
 */
public class Scan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in); 
      
      System.out.print("Nama : ");
      String nama = sc.nextLine(); 
      
      System.out.print("Usia : ");
      int umur = sc.nextInt();
      
      System.out.println("Nama Santri : " + nama +
                ", umur : " + umur + " tahun");
      
    } 
    
    
}
