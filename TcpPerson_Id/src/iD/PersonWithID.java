package iD;

import java.io.Serializable;

public class PersonWithID implements Serializable {

	private String id;
	private String name;
	private int age;

	public PersonWithID(String id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	@Override
	public String toString() {
		return "PersonWithID{id='" + id + "', name='" + name + "', age=" + age + "}";
	}
}
