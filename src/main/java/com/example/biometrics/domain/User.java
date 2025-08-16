package com.example.biometrics.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "users")
public class User {

	@Id
	@Column(name = "user_id", columnDefinition = "BINARY(16)")
	private UUID userId;

	private String name;
	@Column(unique = true)
	private String email;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Session> sessions = new ArrayList<>();

	public User() {
	}

	public User(UUID userId, String name, String email) {
		this.userId = userId;
		this.name = name;
		this.email = email;
	}

	public UUID getUserId() {
		return userId;
	}

	public void setUserId(UUID userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Session> getSessions() {
		return sessions;
	}

	public void setSessions(List<Session> sessions) {
		this.sessions = sessions;
	}

}
