package com.TaskManager.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditLogs  {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDateTime timestamp=LocalDateTime.now();
	private String action;
	private Long taskId;
	private String updateContent;
	
	public Long getId() {
		return id;
	}
public void setId(Long id) {
	this.id=id;
}
public String getAction() {
	return action;
}
public boolean setAction(String action) {
	this.action=action;
	return false;
}
public Long getTaskId() {
	return taskId;
}
public void setTaskId(Long taskId) {
	this.taskId=taskId;
}
public String getUpdateContent() {
	return updateContent;
}
public void setUpdateContent(String updateContent) {
	this.updateContent=updateContent;
}
public LocalDateTime getTimestamp() {
	return timestamp;
}
public  void setTimestamp(LocalDateTime timestamp ) {
	this.timestamp=timestamp;
	
}
}
