/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Service.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/14 09:52:21 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 11:35:04 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.hotel;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Service {

    private List<Room> rooms = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {

        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                r.update(roomType, roomPricePerNight);
                return;
            }
        }
        rooms.add(new Room(roomNumber, roomType, roomPricePerNight));
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {

        User user = users.stream().filter(u -> u.getId() == userId).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        Room room = rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        LocalDate localCheckIn = checkIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate localCheckOut = checkOut.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        for (Booking b : bookings) {
            
            if (b.getRoomNumber() == roomNumber && b.overlaps(localCheckIn, localCheckOut)) {
                throw new IllegalArgumentException("Room already booked");
            }
        }
        
        Booking booking = new Booking(user, room, localCheckIn, localCheckOut);
        user.debit((int) booking.getTotalPrice());
        bookings.add(booking);
    }

    public void printAll() {

        System.out.println("=== ROOMS ===");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }
        
        System.out.println("=== BOOKINGS ===");
        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    public void setUser(int userId, int balance) {
        
        for (User u : users) {
            if (u.getId() == userId) {
                return ;
            }
        }
        users.add(new User(userId, balance));
    }

    public void printAllUsers() {

        System.out.println("=== USERS ===");
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }

}
