/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Transaction.java                                   :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/13 15:30:04 by Younes            #+#    #+#             */
/*   Updated: 2025/12/13 16:30:03 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */


package com.bank;

import java.time.LocalDate;

public class Transaction {

    private final LocalDate date;
    private final int amount;
    private final int balance;
    private final TransactionCategory category;

    public Transaction(LocalDate date, int amount, int balance, TransactionCategory category) {

        this.date = date;
        this.amount = amount;
        this.balance = balance;
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public int getBalance() {
        return balance;
    }

    public TransactionCategory getCategory() {
        return category;
    }

}
