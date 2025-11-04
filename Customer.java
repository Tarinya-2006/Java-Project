/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author Dell
 */
public class Customer extends User {
     private String name;
    
    public Customer(String userName, String password) {
        super(userName, password);
        this.name = name;

    }
    
     @Override
    public void logIn() {
        System.out.println("Customer " + getUserName() + " logged in successfully.");
    }

    @Override
    public void logOut() {
        System.out.println("Customer " + getUserName() + "  is logging out.");
    }
    
    public void viewPetSupply(){
        System.out.println("Customer " + name + " is viewing pet supplies.");
    }
    public void searchPetSupply() {
        System.out.println("Customer " + name + " is Searching pet supplies.");
    }
    public void orderPetSupply() {
        System.out.println("Customer " + name + " is Ordering pet supplies.");
    }
}
