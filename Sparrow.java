package com.tka.Java_1_8_Bird_Sound_Task;

public class Sparrow extends Bird{
	public Sparrow() {
		
	}
	public Sparrow(String sound) {
		System.out.println("Sparrow Sound: " + sound+"Constructor");
	}
	public void sparrowSound1(String sound) {
        System.out.println("Sparrow Sound: " + sound+"Instance Method");
    }
	
	public static void sparrowSound2(String sound) {
        System.out.println("Sparrow Sound: " + sound+"Static Method");
    }
}
