/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner userInput= new Scanner(System.in);
        System.out.print("Hi, what is your name? ");
        String name= userInput.nextLine();
        
        System.out.print(name+" what is your favourite meal? ");
        String Fmeal= userInput.nextLine();
        
        //priming input:
        System.out.println(name+" are you hungry?");
        String hunger= userInput.nextLine().toLowerCase();
        
        while ("yes".equals(hunger)){
            System.out.println("take a bite of "+ Fmeal);
            
            System.out.println("Are you still hungry?");
            hunger= userInput.nextLine().toLowerCase();
        }
        while(!hunger.equalsIgnoreCase("yes") && (!hunger.equalsIgnoreCase("no"))){
            System.out.println("please enter either YES or NO");
            
            System.out.println("Are you still hungry?");
            hunger= userInput.nextLine().toLowerCase();
        }
        System.out.println("YEY!! You are full");
    }
    
}
