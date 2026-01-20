package com.TaskManager.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TaskManager.Entity.AuditLogs;

public interface AuditLogsRepository extends JpaRepository<AuditLogs, Long>{

	void getAllLogs();

}
