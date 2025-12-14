/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Room.java                                          :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/12/14 09:21:56 by Younes            #+#    #+#             */
/*   Updated: 2025/12/14 09:25:51 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package com.hotel;

public class Room {

    private final int roomNumber;
    private RoomType type;
    private int pricePerNight;

    public Room(int roomNumber, RoomType type, int pricePerNight) {

        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Invalid room price");
        }

        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomType getType() {
        return type;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void update(RoomType type, int pricePerNight) {
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "Room [roomNumber=" + roomNumber +
                ", type=" + type +
                ", pricePerNight=" + pricePerNight + "]";
    }

}
