package com.TaskManager.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManager.Entity.AuditLogs;
import com.TaskManager.Entity.Task;
import com.TaskManager.Service.AuditLogsService;
import com.TaskManager.Service.TaskService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/tasks")
public class TaskController {
@Autowired
private  TaskService taskService;

@PostMapping("/saveTask")
public Task saveTask(@RequestBody Task task) {
	return taskService.SaveTask(task);

}

@PutMapping("/updateTask/{id}")
public Task updateTask(@PathVariable("id") Long id,@RequestBody Task task ) {
	return taskService.updatetask(id,task);
	
}
@DeleteMapping("/deleteTask/{id}")
public void deleteTask(@PathVariable Long id) {
	taskService.deleteTaskById(id) ;
}
	

@GetMapping("/getAllTask")
public List<Task> getAllTask() {
	return taskService.getAll();
	
}

} 
