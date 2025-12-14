/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   User.java                                          :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/14 09:18:27 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 09:21:01 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.hotel;

public class User {
    
    private final int id;
    private int balance;


    public User(int id, int balance) {
        
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public void debit(int amount) {
        
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", balance=" + balance + "]";
    }

}
