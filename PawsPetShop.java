/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

import Class.Cashier;
import Class.Customer;
import Class.Manager;
import Class.Order;
import Class.PetSupply;

/**
 *
 * @author Dell
 */
public class PawsPetShop {
    public static void main(String[] args) {
       
        Manager manager = new Manager("tarinya", "126##", "Tarinya");
        Cashier cashier = new Cashier("mevanja", "123##");
        Customer customer = new Customer("shanaya", "124##");

       
        System.out.println("--- Manager Menu ---");
        manager.logIn();
        manager.viewPetSupply();
        manager.addNewPetSupply();
        manager.createNewUserAccount("NewCashier");
        manager.logOut();

        
        System.out.println("\n--- Cashier Menu---");
        cashier.logIn();
        cashier.viewPetSupply();
        cashier.addPetSupply();
        cashier.searchPetSupply();
        cashier.logOut();

       
        System.out.println("\n--- Customer Menu ---");
        customer.logIn();
        customer.viewPetSupply();
        customer.searchPetSupply();
        customer.orderPetSupply();
        customer.logOut();

        
        System.out.println("\n--- Pet Supply ---");
        PetSupply petSupply = new PetSupply(1, "Dog Food", "Food", "Pedigree", 50.0);
        System.out.println("Pet Supply Name: " + petSupply.getName());
        System.out.println("Pet Supply Price: " + petSupply.getPrice());

       
        System.out.println("\n--- Order---");
        Order order = new Order(101, 1, 100.0);
        System.out.println("Order ID: " + order.getOrderid());
        System.out.println("Order Total Price: " + order.getTotalprice());
    }

    
}
