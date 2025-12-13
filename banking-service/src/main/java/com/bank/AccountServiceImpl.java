/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   AccountServiceImpl.java                            :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/13 15:30:25 by Younes            #+#    #+#             */
/*   Updated: 2025/12/13 16:40:47 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.bank;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AccountServiceImpl implements AccountService {

    private final List<Transaction> transactions = new ArrayList<>();
    private int maxWidth = 10;
    private int balance = 0;

    @Override
    public void deposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        transactions.add(new Transaction(LocalDate.now(), amount, balance, TransactionCategory.DEPOSIT));
        maxWidth = Math.max(maxWidth, String.valueOf(amount).length());
    }

    @Override
    public void withdraw(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
        transactions.add(new Transaction(LocalDate.now(), amount, balance, TransactionCategory.WITHDRAW));
        maxWidth = Math.max(maxWidth, String.valueOf(amount).length());
    }

    @Override
    public void printStatement() {

        System.out.printf("%-" + 10 + "s || %-" + maxWidth + "s || %-" + maxWidth + "s%n",
                "Date", "Amount", "Balance");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (int i = transactions.size() - 1; i >= 0; i--) {

            Transaction t = transactions.get(i);

            System.out.printf("%-" + 10 + "s || %-" + maxWidth + "s || %-" + maxWidth + "d%n",
                    t.getDate().format(formatter).toString(),
                    t.getCategory() == TransactionCategory.WITHDRAW ? ("-" + t.getAmount()) : t.getAmount(),
                    t.getBalance());
        }
    }

}
