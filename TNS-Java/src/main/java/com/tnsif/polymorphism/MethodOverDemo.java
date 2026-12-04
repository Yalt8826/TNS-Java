package com.tnsif.polymorphism;

import java.util.Scanner;

class HotelBooking{
	double calculateBooking(int days) {
	 return days*1500;
	}

	double calculateBooking(int days, String roomType) {
		if(roomType.equalsIgnoreCase("Delux")) {
			return days*2500;
	}
		else if(roomType.equalsIgnoreCase("suite")) {
			return days*4000;
		}
		else {
			return days*1500;
		}
}
	double calculateBooking(int days,String roomType, int extraguest) {
		double roomCharge=calculateBooking(days,roomType);
		double guestCharge=extraguest*days*500;
		return roomCharge+guestCharge;
	}
}

public class MethodOverDemo {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	 HotelBooking n=new  HotelBooking();

	 System.out.println("enter the number of days");
	 int days=sc.nextInt();

	 System.out.println("enter the roomtype");
	 String type=sc.next();

	 System.out.println("enter extra guest");
	 int guest=sc.nextInt();

	 System.out.println("basic booking "+n.calculateBooking(days));
	 System.out.println("room booking "+n.calculateBooking(days, type));
	 System.out.println("final booking amount "+n.calculateBooking(days, type, guest));

}
}
