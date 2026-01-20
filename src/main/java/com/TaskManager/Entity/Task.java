package com.TaskManager.Entity;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Task {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
private String description;
private LocalDateTime createdAt;
private LocalDateTime lastUpdate;

@PrePersist
public void onCreate() {
    this.createdAt = LocalDateTime.now();
    this.lastUpdate = LocalDateTime.now();
}

@PreUpdate
public void onUpdate() {
    this.lastUpdate = LocalDateTime.now();
}

public Long getId() {
	return id;	
}
public void setId(Long id) {
	this.id=id;
}
public String getTitle() {
	return title;
}
 	public void setTitle(String title) {
 		this.title=title;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description=description;
}
public LocalDateTime getCreatedAt() {
	return createdAt;
}
public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt=createdAt;
}
public LocalDateTime getLastUpdate() {
	return lastUpdate;
}
public void setLastUpdate(LocalDateTime lastUpdate) {
	this.lastUpdate=lastUpdate;
}
}


