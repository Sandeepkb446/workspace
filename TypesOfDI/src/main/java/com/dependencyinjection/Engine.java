package com.dependencyinjection;

public interface Engine {
	 void runEngine();
}

class ElectricEngine implements Engine{
	public void runEngine() {
		System.out.println("Electric engine Started");
	}
}
class PetrolEngine implements Engine{
	public void runEngine() {
		System.out.println("Petrol engine Started");
	}
}
