package com.petbackend.entity;

import jakarta.persistence.*;

@Entity
public class Dog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String breed;
    private int age;
    private boolean adopted = false;
    private String imageName;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBreed() {
		return breed;
	}
	public void setBreed(String breed) {
		this.breed = breed;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public boolean isAdopted() {
		return adopted;
	}
	public void setAdopted(boolean adopted) {
		this.adopted = adopted;
	}
	public String getImageName() {
		return imageName;
	}
	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
	public Dog(Long id, String name, String breed, int age, boolean adopted, String imageName) {
		super();
		this.id = id;
		this.name = name;
		this.breed = breed;
		this.age = age;
		this.adopted = adopted;
		this.imageName = imageName;
	}
	@Override
	public String toString() {
		return "Dog [id=" + id + ", name=" + name + ", breed=" + breed + ", age=" + age + ", adopted=" + adopted
				+ ", imageName=" + imageName + "]";
	}
	public Dog() {
		super();
		// TODO Auto-generated constructor stub
	}

    // Getters and Setters
    
    
}