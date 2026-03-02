/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.markapp;

/**
 *
 * @author lab_services_student
 */
import javax.swing.JOptionPane;
public class MarkApp {

    public static void main(String[] args) {
        
        String input = JOptionPane.showInputDialog("Enter your mark");
        int mark = Integer.parseInt(input);// Covert string input into an interger
        
        if ((mark >100)|| (mark <0)){
            
            JOptionPane.showMessageDialog(null, "Invalid!");
        }
        else if (mark>+50){
            JOptionPane.showMessageDialog(null, "Passed");
        }
        else
            JOptionPane.showMessageDialog(null, "Failed");
    }
}
