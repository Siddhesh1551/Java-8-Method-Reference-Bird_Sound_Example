package com.tka.Java_1_8_Bird_Sound_Task;

public class Main {
	public static void main(String[] args) {
		
		//Static Method Reference
        Sound sound1 = Bird::birdSound;
        sound1.printSound("Bird is chirping");

        //Instance Method Reference
        Voice voice = new Voice();
        Sound sound2 = voice::myVoice;
        sound2.printSound("Hello");

        //Constructor Reference
        Sound sound3 = Voice::new;
        sound3.printSound("Constructor is called");

        //Sparrow Instance Method Reference
        Sparrow sparrow = new Sparrow();
        Sound sSound1 = sparrow::sparrowSound1;
        sSound1.printSound("cheep cheep...");
        //Static
        Sound sSound2=Sparrow::sparrowSound2;
        sSound2.printSound("cheep cheep...");
        //Constructor
        Sound sSound3=Sparrow::new;
        sSound3.printSound("cheep cheep...");
        

        //Parrot Instance Method Reference
        Parrot parrot = new Parrot();
        Sound pSound1 = parrot::parrotSound1;
        pSound1.printSound("squawk squawk...");
        //Static
        Sound pSound2=Parrot::parrotSound2;
        pSound2.printSound("squawk squawk...");
        //constructor
        Sound pSound3=Parrot::new;
        pSound3.printSound("squawk squawk...");
	}
}
