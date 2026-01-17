/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simplecalculator;

/**
 *
 * @author User
 */
public class SimpleCalculator {

    public double add(double a, double b){
        return a+b;
    }
    
    public double sub(double a, double b){
        return a-b;
    }
    
    public double mul(double a, double b){
        return a*b;
    }
    
    public double div(double a, double b){
        if(b==0){
            System.out.println("Error : Division by zero!");
            return 0;
        }
        return a/b;
    }
}
