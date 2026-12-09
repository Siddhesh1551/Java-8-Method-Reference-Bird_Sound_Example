package com.tka.Java_1_8_Bird_Sound_Task;

public class Parrot extends Bird{
	
	public Parrot() {
		
	}
	public Parrot(String sound) {
		System.out.println("Parrot Sound: " + sound+"Constructor");
	}
	public void parrotSound1(String sound) {
        System.out.println("Parrot Sound: " + sound+"Instance Method");
    }
	public static void parrotSound2(String sound) {
        System.out.println("Parrot Sound: " + sound+"Static Method");
    }
}
