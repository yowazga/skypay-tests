/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   App.java                                           :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/13 15:29:38 by Younes            #+#    #+#             */
/*   Updated: 2025/12/13 17:26:15 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.bank;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        AccountService account = new AccountServiceImpl();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            
            System.out.println("\nEnter a command: DEPOSIT, WITHDRAW, PRINT, EXIT");
            String command = scanner.nextLine().trim().toUpperCase();

            switch (command) {
                case "DEPOSIT":
                    System.out.println("Enter amount to deposit: ");
                    try {
                        int amount = Integer.parseInt(scanner.nextLine());
                        account.deposit(amount);
                        System.out.println("Deposited " + amount + " successfully.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "WITHDRAW":
                    System.out.println("Enter amount to withdraw:");
                    try {
                        int amount = Integer.parseInt(scanner.nextLine());
                        account.withdraw(amount);
                        System.out.println("Withdrew " + amount + " successfully.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a number.");
                    } catch (IllegalArgumentException e) {
                        System.err.println("Error: " + e.getMessage());
                    }
                    break;
                case "PRINT":
                    account.printStatement();
                    break;
                case "EXIT":
                    running = false;
                    System.out.println("Exiting program.");
                    break;
            
                default:
                    System.out.println("Unknown command. Please try again.");
                    break;
            }
        }
        scanner.close();
    }
}
