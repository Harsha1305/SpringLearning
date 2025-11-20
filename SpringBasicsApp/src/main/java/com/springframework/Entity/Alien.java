package com.springframework.Entity;

public class Alien {

	private int age;
	private Computer computer;
	

//	public Alien()
//	{
//		System.out.println("The Alien object is created .....");
//	}
	
	public Alien(int age) {
		this.age = age;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		System.out.println("The age value has been set");
		this.age = age;
	}

	public void code()
	{
		System.out.println("Code executed...............");
		System.out.println("The age of the alien is "+ age);
		computer.compile();
	}

	public Computer getComputer() {
		return computer;
	}

	public void setComputer(Computer computer) {
		this.computer = computer;
	}

}
