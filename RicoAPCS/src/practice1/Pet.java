package practice1;

public abstract class Pet { // is-a
	private String name;
	
	public Pet(String petName) {
		this.name = petName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public abstract String speak();
}
