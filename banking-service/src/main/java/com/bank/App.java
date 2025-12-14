/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   App.java                                           :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/13 15:29:38 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 11:44:24 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.bank;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        AccountService account = new AccountServiceImpl();

        // simple test
        {
            try {
                account.deposit(1000);
                account.deposit(2000);
                account.withdraw(500);
                account.printStatement();
                
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }

        }

        // test with CLI
        // {
        //     Scanner scanner = new Scanner(System.in);
        //     boolean running = true;

        //     while (running) {
                
        //         System.out.println("\nEnter a command: DEPOSIT, WITHDRAW, PRINT, EXIT");
        //         System.out.print("-> ")
        //         String command = scanner.nextLine().trim().toUpperCase();

        //         switch (command) {
        //             case "DEPOSIT":
        //                 System.out.print("Enter amount to deposit: ");
        //                 try {
        //                     int amount = Integer.parseInt(scanner.nextLine());
        //                     account.deposit(amount);
        //                     System.out.println("Deposited " + amount + " successfully.");
        //                 } catch (NumberFormatException e) {
        //                     System.out.println("Invalid amount. Please enter a number.");
        //                 } catch (IllegalArgumentException e) {
        //                     System.out.println("Error: " + e.getMessage());
        //                 }
        //                 break;
        //             case "WITHDRAW":
        //                 System.out.print("Enter amount to withdraw:");
        //                 try {
        //                     int amount = Integer.parseInt(scanner.nextLine());
        //                     account.withdraw(amount);
        //                     System.out.println("Withdrew " + amount + " successfully.");
        //                 } catch (NumberFormatException e) {
        //                     System.out.println("Invalid amount. Please enter a number.");
        //                 } catch (IllegalArgumentException e) {
        //                     System.err.println("Error: " + e.getMessage());
        //                 }
        //                 break;
        //             case "PRINT":
        //                 account.printStatement();
        //                 break;
        //             case "EXIT":
        //                 running = false;
        //                 System.out.println("Exiting program.");
        //                 break;
                
        //             default:
        //                 System.out.println("Unknown command. Please try again.");
        //                 break;
        //         }
        //     }
        //     scanner.close();
        // }
    }
}
