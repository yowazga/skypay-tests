/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   AccountService.java                                :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/13 15:29:47 by Younes            #+#    #+#             */
/*   Updated: 2025/12/13 15:29:48 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.bank;

public interface AccountService {

    void deposit(int amount);

    void withdraw(int amount);
    
    void printStatement();

}
