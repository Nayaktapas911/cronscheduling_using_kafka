package com.cronscheduling.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

@Service
public class DynamicSchedulerService {

	private final ThreadPoolTaskScheduler scheduler;
	private final Map<String, ScheduledFuture<?>> scheduledTaskMap = new ConcurrentHashMap<>();

	public DynamicSchedulerService(ThreadPoolTaskScheduler scheduler) {
		this.scheduler = scheduler;
	}

	public void scheduleTask(String jobId, String cronExpression) {
		// cancel if already exists
		if (scheduledTaskMap.containsKey(jobId)) {
			scheduledTaskMap.get(jobId).cancel(false);// cancel previous job if exists
		}

		ScheduledFuture<?> future = scheduler.schedule(() -> {
			System.out.println("Dynamic task running at " + System.currentTimeMillis());
		}, new CronTrigger(cronExpression));
		scheduledTaskMap.put(jobId, future);
	}// here .schedule() is used to scheduled a new task
	   // A CronTrigger built with the user-provided cron expression.

	// Stop a specific task
	public void stopTask(String jobId) {
		ScheduledFuture<?> future = scheduledTaskMap.get(jobId);
		if (future != null) {
			future.cancel(false);
			scheduledTaskMap.remove(jobId);
		}
	}

	// Stop all tasks
	public void stopAllTasks() {
		scheduledTaskMap.values().forEach(future -> future.cancel(false));
		scheduledTaskMap.clear();
	}

	// Get current job IDs
	public Map<String, Boolean> listJobs() {
		Map<String, Boolean> status = new ConcurrentHashMap<>();
		scheduledTaskMap.forEach((id, future) -> status.put(id, !future.isCancelled()));
		return status;
	}
}
