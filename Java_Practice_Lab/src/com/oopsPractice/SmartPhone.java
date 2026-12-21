package com.oopsPractice;
//**********A Java class can extend only one class, but it can implement multiple interfaces.
//Java:
//1.Create two interfaces:
//Camera → takePhoto()
//MusicPlayer → playMusic()
//Create a class SmartPhone that implements both interfaces.

public class SmartPhone implements Camera,MusicPlayer{

	public static void main(String[] args) {
		SmartPhone s=new SmartPhone();
		s.playMusic();
		s.takePhoto();
	}

	@Override
	public void playMusic() {
		System.out.println("This is from Music Player Interface");
		System.out.println("****Smart Phone is Playing the Music*****");
		
	}

	@Override
	public void takePhoto() {
		System.out.println("This is from Camera Interface");
		System.out.println("*******Smart phone is taking the photo******");
		
	}

}
