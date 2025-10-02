/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package praktikum3;
import java.io.BufferedReader;
  import java.io.InputStreamReader;
  import java.io.IOException;
import javax.swing.JOptionPane;



import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Praktikum3 {

      public static void main(String[] args)throws IOException {
          
          String nama = JOptionPane.showInputDialog("Masukkan nama:");
          String umurStr = JOptionPane.showInputDialog("Masukkan umur:");
          int umur = Integer.parseInt(umurStr);

           JOptionPane.showMessageDialog(null, 
              "Halo " + nama + ", umur kamu " + umur + " tahun.");
           
//          BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

//          System.out.print("Masukkan nama: ");
//          String nama = br.readLine();
//
//          System.out.print("Masukkan umur: ");
//          int umur = Integer.parseInt(br.readLine());
//
//          System.out.println("Halo " + nama + ", umur kamu " + umur + " tahun.");

              
//          Scanner scanner = new Scanner(System.in);
//
//          System.out.print("Masukkan nama: ");
//          String nama = scanner.nextLine();
//
//          System.out.print("Masukkan umur: ");
//          int umur = scanner.nextInt();
//
//          System.out.println("Halo " + nama + ", umur kamu " + umur + " tahun.");
      }
  }
    
    

