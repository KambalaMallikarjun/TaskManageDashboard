package com.TaskManager.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManager.Entity.AuditLogs;
import com.TaskManager.Service.AuditLogsService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/tasks")

public class AuditLogsController {
	
	@Autowired
	private AuditLogsService auditlogsService;

    @GetMapping("/getAllLogs")
    public List<AuditLogs> getAllLogs() {
        return auditlogsService.getAllLogs();
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

