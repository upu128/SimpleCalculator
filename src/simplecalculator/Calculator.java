/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simplecalculator;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        SimpleCalculator calc = new SimpleCalculator();
        int choice;
        
        do{
        
        System.out.println("\n\n======== Simple Calculator ========");
        System.out.println("\n1. Addition");
        System.out.println("2. Substraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        System.out.println("\nEnter your choice : ");
        
        choice = input.nextInt();
        
        if(choice >=1 && choice <=4){
            
            System.out.println("Enter first number : ");
            double num1 = input.nextDouble();
            
            System.out.println("Enter the second number : ");
            double num2 = input.nextDouble();
            
            double result = 0;
            
            switch(choice){
                case 1:
                    result = calc.add(num1, num2);
                    break;
                    
                case 2:
                    result = calc.sub(num1, num2);
                    break;
                    
                case 3:
                    result = calc.mul(num1, num2);
                    break;
                    
                case 4:
                    result = calc.div(num1, num2);
                    break;
            }
        
            System.out.println("Result = " + result);
            
        }else if(choice == 5){
            System.out.println("Exiting...");
        }else{
            System.out.println("Invalid choice!");
        }
        
        }while(choice != 5);
        
        input.close();

    }
}