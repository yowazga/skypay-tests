/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   App.java                                           :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/14 09:15:21 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 11:40:35 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.hotel;

import java.util.Date;

public class App
{

    private static Date setDate(int year, int month, int day) {
        
        java.time.LocalDate localDate = java.time.LocalDate.of(year, month, day);
        return Date.from(localDate.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
    }
    public static void main( String[] args )
    {
        Service service = new Service();

        System.out.println("Create Rooms...");
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        System.out.println("Create Users...");
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        try {
            System.out.println("User 1 booking Room 2...");
            service.bookRoom(1, 2,
                    setDate(2026, 6, 30),
                    setDate(2026, 7, 7));
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("User 1 booking Room 2...");
            service.bookRoom(1, 2,
                setDate(2026, 7, 7),
                setDate(2026, 6, 30));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("User 1 booking Room 1...");
            service.bookRoom(1, 1,
                setDate(2026, 7, 7),
                setDate(2026, 7, 8));
            } catch (Exception e) {
                System.out.println(e.getMessage());
        }
        try {
            System.out.println("User 2 booking Room 1...");
            service.bookRoom(2, 1,
                setDate(2026, 7, 7),
                setDate(2026, 7, 9));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
        try {
            System.out.println("User 2 booking Room 3...");
            service.bookRoom(2, 3,
                setDate(2026, 7, 7),
                setDate(2026, 7, 8));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Update Room 1...");
        service.setRoom(1, RoomType.SUITE, 10000);

        service.printAll();
        service.printAllUsers();
    }
}
