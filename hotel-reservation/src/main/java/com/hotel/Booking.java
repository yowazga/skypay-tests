/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Booking.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/14 09:27:53 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 11:34:12 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {

    private final int userId;
    private final int roomNumber;
    private final RoomType roomType;
    private final int roomPricePerNight;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final long nights;
    private final long totalPrice;

    public Booking(User user, Room room, LocalDate checkIn, LocalDate checkOut) {
        
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("Invalid booking period");
        }

        this.userId = user.getId();
        this.roomNumber = room.getRoomNumber();
        this.roomType = room.getType();
        this.roomPricePerNight = room.getPricePerNight();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        this.totalPrice = nights * roomPricePerNight;
    }

    public boolean overlaps(LocalDate in, LocalDate out) {

        return !(out.isEqual(checkIn) || out.isBefore(checkIn))
                || in.isEqual(checkOut) || in.isAfter(checkOut);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return "Booking [userId=" + userId +
                ", roomNumber=" + roomNumber + ", roomType=" + roomType + 
                ", roomPricePerNight=" + roomPricePerNight +
                ", checkIn=" + checkIn + ", checkOut=" + checkOut + 
                ", total=" + totalPrice + "]";
    }

}
