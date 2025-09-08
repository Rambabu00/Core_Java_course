package Object_Oriented_Programming.Input;

import java.io.BufferedReader;
import java.io.IOException; 
import java.io.InputStreamReader;
import java.util.Scanner;
 

public class Input {
    public void show() throws IOException {

        // int num = System.in.read(); // using this syntax we get ascci values of
        // numbers thats not the use if u enter big numbers it gives first digit ascci
        // value
        // System.out.println(num);

        /// BufferedReader
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(in);
         System.out.println("enter number num1 .....");
        int num1 = Integer.parseInt(br.readLine());
            
        System.out.println(num1+" this num1 takes using BufferedReader.....");
            

        // Scanner class 
        
        Scanner sc = new Scanner(System.in);
           System.out.println("enter number  num2....."); 
        int num2 = sc.nextInt();
          System.out.println(num2+" this num2 takes using Scanner class.....");
         
        sc.close();
          br.close();


    }
}
