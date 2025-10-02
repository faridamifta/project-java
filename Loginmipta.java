/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginmipta;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Loginmipta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

          System.out.print("Masukkan username: ");
          String user = scanner.nextLine();

          System.out.print("Masukkan password: ");
          String pass = scanner.nextLine();

          if (user.equals("farida") && pass.equals("33456")) {
              System.out.println("yuhuuuuu berhasil " + user + "?????????");
          } else {
              System.out.println("cieee gagal.");
          }
      }
  }
  
    
