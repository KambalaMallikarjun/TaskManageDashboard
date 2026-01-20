package com.TaskManager.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManager.Entity.AuditLogs;
import com.TaskManager.Entity.Task;
import com.TaskManager.Repository.AuditLogsRepository;
import com.TaskManager.Repository.TaskRepository;

@Service
public class AuditLogsService {

	@Autowired
	private AuditLogsRepository auditlogsRepository;
	@Autowired
	private TaskRepository taskRepository;
	
@Autowired
private TaskService taskService;


public void logCreate(Task task) {
    saveLog(task, "Create Task",
            "title: \"" + task.getTitle() + "\"",
            "description: \"" + task.getDescription() + "\"");
}

public void logUpdate(Task task) {
    saveLog(task, "Update Task",
            "description: \"Updated description\"",
            null);
}

public void logDelete(Task task) {
    saveLog(task, "Delete Task", "-", null);
}

private void saveLog(Task task, String action, String updatedContent, String notes) {
    AuditLogs log = new AuditLogs();
    log.setTimestamp(LocalDateTime.now());
    log.setAction(action);
    log.setTaskId(task.getId());
    log.setUpdateContent(updatedContent);
   

    auditlogsRepository.save(log);
}

public List<AuditLogs> getAllLogs() {
    return auditlogsRepository.findAll();
}
}

	
	
	

