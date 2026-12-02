package oop;

public abstract class Animal {
	
	public abstract void sound();
	
	private String name;
	
	Animal(){}
	
	Animal(String name){
		this.name = name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

}
