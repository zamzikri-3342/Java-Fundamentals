package OOP;

public class Cat extends Animal {

	/*
	 * OOP Concpet 
	 * 1. Inheritance - subclass cat, superclass animal 
	 * 2. Abstraction - override superclass method in subclass
	 * 3. Encapsulation - make data as private to control data access
	 * 4. Polymorphism - same method different behaviour
	 */
	
	private String name;
	
	Cat(String name){
		this.name = name;
	}
	
	Cat(){	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public void sound(){
		System.out.println("Meow");
	}
	
	public static void main (String [] args) {
		Cat cat = new Cat();
		
		cat.sound();
		
		cat.setName("Boo");
		String catName = cat.getName();
		
		System.out.println(catName);
	}
}
