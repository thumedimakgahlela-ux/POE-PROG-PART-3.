/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;
import java.util.Scanner;
/**
 *
 * @author Thumedi
 */
public class PoePart1 {

    public static void main(String[] args) {
    //Declarations
    String FirstName;
    String LastName;
    String Username;
    String Password;
    String Cellphone;
    Scanner input = new Scanner(System.in);
    
    //Prompt the user 
    System.out.println("Enter your First name:");
    FirstName = input.nextLine();
    System.out.println("Enter your last name:");
    LastName = input.nextLine();
    System.out.println("Enter your Username:");
    Username = input.nextLine();
    System.out.println("Enter your Password:");
    Password = input.nextLine();
    System.out.println("Enter your cellphone number starting with an international code +27");
    Cellphone = input.nextLine();
    }
}
 //Check username
 public String registerUser(String Username,String Password,String Cellphone){
 if (checkUsername(Username)) {
     System.out.print("Username successfully captured.");
    }
 else{
     System.out.print("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
    if (checkPasswordComplexity(Password)) {       
        System.out.println("Password successfully captured.");
    } else{
             System.out.println("Username is not correctly formatted;please ensure that your password contains atleast eight characters,a capital latter,a number,and a special character.");
             }
    if (checkCellphone(Cellphone)){
        System.out.print("CellPhone Number successfully added.");
     }
    {
        
    }
  }else{
         System.out.print("CellPhone number incorrectly formatted or does not contain international code.");
         }
    }
    public static boolean checkUsername(String Username){
        return Username.contains("_") && Username.length() <=5;
        
    }
    public static boolean checkPasswordComplexity(String Password) {
     
        boolean hasUpperCase = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;
        
        for (int i =0; i < Password.length(); i++) {
            char ch = Password.charAt(i);
            if(Character.isUpperCase(ch)) {
                hasUpperCase = true;
            }else if (Character.isDigit(ch)) {
                hasDigit = true;
            }else if (!Character.isLetterOrDigit(ch)) {
                hasSpecialChar = true;
            }
        }
        return Password.length() >=8 && hasUpperCase && hasDigit && hasDigit && hasSpecialChar;
    }
    public static boolean checkCellphone(String phoneNumber) {
        String regex ="^\\+[0-9]{1,3}[0-9]{1,10}$";
        return phoneNumber.matches(regex);
    }
    public static boolean loginUser(String Username,String Password) {
    boolean UsernameMatch = Username.equals(this.Username);
    boolean PasswordMatch = password.equals(this.password);
    return UsernameMatch && PasswordMatch;
                 }
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            String FirstName = null;
            String lastName = null;
            return "Welcome" + FirstName +" " +lastName + "it is great to see you again";
        }
    
     
    }
    
    
      
         
     
    

    

