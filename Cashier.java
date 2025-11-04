/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;


public class Cashier extends User {
    private String name;
    

    public Cashier(  String userName,String password) {
        super(userName, password);
        this.name = name;

        
    }
    
    @Override
    public void logIn() {
        System.out.println("Cashier " + getUserName() + " logged in successfully.");
    }

    @Override
    public void logOut() {
        System.out.println("Cashier " + getUserName()  + "  is logging out.");
    }
    
 
    public void viewPetSupply(){
        System.out.println("Cashier " + name + " is viewing pet supplies.");
    }
    public void searchPetSupply() {
        System.out.println("Cashier " + name + " is Searching pet supplies.");
    }
    
    public void addPetSupply() {
        System.out.println("Cashier " + name + " is adding a new pet supply.");
    
    }

    
}

    