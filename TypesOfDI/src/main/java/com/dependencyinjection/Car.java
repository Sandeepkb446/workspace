package com.dependencyinjection;

public class Car 
{
	String brandName;
	String modelName;
	Engine engine;
	
	//This is Constructor inj , Mandatory  and immutable
	
    public Car(String brandName, String modelName, Engine engine) {
		this.brandName = brandName;
		this.modelName = modelName;
		this.engine = engine;
	}
    //This is setter injection Optional, mutable
    public void setEngine( Engine  _engine) {
    	engine=_engine;
    }
	public static void main( String[] args )
    {
		Car car = new Car("Tata" , "Nexon", new PetrolEngine());
        // Car car = new Car( );
		
         Engine engine = new ElectricEngine();
         car.setEngine(engine);
         
    }
}
