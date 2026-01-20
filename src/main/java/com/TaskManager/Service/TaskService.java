package com.TaskManager.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManager.Entity.AuditLogs;
import com.TaskManager.Entity.Task;
import com.TaskManager.Repository.AuditLogsRepository;
import com.TaskManager.Repository.TaskRepository;

@Service
public class TaskService {
	 @Autowired
	 private TaskRepository taskRepository;
	 @Autowired
	private AuditLogsRepository auditlogsRepository;

	public Task updatetask( Long id,Task task){
		Task tk=taskRepository.findById(id)
		 .orElseThrow(() -> new RuntimeException("Task not found"));
		tk.setTitle(task.getTitle());
		tk.setDescription(task.getDescription());
		 tk.setCreatedAt(LocalDateTime.now());
		 return taskRepository.save(task);
	}

	public void deleteTaskById(Long id) {
		 Task task = taskRepository.findById(id)
			        .orElseThrow(() -> new RuntimeException("Task not found"));
			    taskRepository.delete(task);
	}
	public Task SaveTask(Task task) {
		Task tk=new Task();
	    tk.getTitle();
		tk.getDescription();
		tk.getCreatedAt();
		return taskRepository.save(task);
	}
	public List<Task> getAll() {
		return taskRepository.findAll();
	}
	public void logCreate(Task task) {
	    saveLog(task, "Create Task",
	            "title: \"" + task.getTitle() + "\"",
	            "description: \"" + task.getDescription() + "\"");
	}

	private void saveLog(Task task, String string, String string2, String string3) {
		auditlogsRepository.getAllLogs();
		
	}

	public void logUpdate(Task task) {
	    saveLog(task, "Update Task",
	            "description: \"Updated description\"",
	            null);
	}

	public void logDelete(Task task) {
	    saveLog(task, "Delete Task", "-", null);
	}
	
	}



