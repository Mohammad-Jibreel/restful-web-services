  package com.in28minutes.restfull_web.restful_web_services.user;

import java.time.LocalDate;
import java.util.List;

import org.springframework.cglib.core.Local;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
@Entity(name="user_details")
public class User {

	public User() {
		
	}
	@Id
	@GeneratedValue
	private int id;
	@OneToMany(mappedBy = "user")
	@JsonIgnore
	private List<Post> posts; 
	public User(int id, String name, LocalDate birthDate) {
		super();
		this.id = id;
		this.name = name;
		this.birthDate = birthDate;
	}
	public int getId() {
		return id;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", birthDate=" + birthDate + ", getId()=" + getId()
				+ ", getName()=" + getName() + ", getBirthDate()=" + getBirthDate() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getBirthDate() {
		return birthDate;
	}
	public List<Post> getPosts() {
		return posts;
	}
	public void setPosts(List<Post> posts) {
		this.posts = posts;
	}
	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}
	@Size(min = 2 ,message="Name should have at least 2 charachaters")
	@JsonProperty("user_name")
	private String name ;
	@Past(message="Birth date should be in the past")
	@JsonProperty("birth_date")

	private LocalDate birthDate;
}
