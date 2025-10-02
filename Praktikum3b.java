/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package praktikum3b;
import javax.swing.JOptionPane;

/**
 *
 * @author ASUS
 */
public class Praktikum3b {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nama = JOptionPane.showInputDialog("Masukkan nama:");
          String umurStr = JOptionPane.showInputDialog("Masukkan umur:");
          int umur = Integer.parseInt(umurStr);
          
         JOptionPane.showMessageDialog(null, 
              "Halo " + nama + ", umur kamu " + umur + " tahun.");
    }
    
}
