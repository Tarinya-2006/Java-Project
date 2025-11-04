/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;


public class Manager extends User {

    private String name;

    public Manager(String username, String password, String name) {
        super(username, password);
        this.name = name;

    }

    @Override
    public void logIn() {
        System.out.println("Manager " + getUserName() + " logged in successfully.");
    }
    
    @Override
    public void logOut() {
        System.out.println("Manager " + getUserName()  + "  is logging out.");
  
    }
    
    public void createNewUserAccount(String user) {
        System.out.println("Created new cashier account for :"+user);
    }

    public void addNewPetSupply() {
        System.out.println("Manager " + name + " is adding a new pet supply.");
    }

    public void viewPetSupply() {
        System.out.println("Manager " + name + " is viewing pet supplies.");
    }

    public void searchPetSupply() {
        System.out.println("Manager " + name + " is searching for a pet supply.");
    }
    
}

   