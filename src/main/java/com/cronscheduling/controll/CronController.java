package com.cronscheduling.controll;

import java.util.Map;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cronscheduling.service.DynamicSchedulerService;

@RestController
@RequestMapping("/api/cron")
public class CronController {

	private final DynamicSchedulerService schedulerService;

	public CronController(DynamicSchedulerService schedulerService) {
		this.schedulerService = schedulerService;
	}

	@PostMapping("/schedule")
	public String scheduleJob(@RequestParam(value = "cron") String cron) {
		String jobId = UUID.randomUUID().toString();
		schedulerService.scheduleTask(jobId, cron);
		System.out.println("The Job Id is: " + jobId + "And the task scheduled with cron: " + cron);
		return "JobId [" + jobId + "] scheduled with cron: " + cron;
	}

	@PostMapping("/stop")
	public String stopJob(@RequestParam(value = "jobId") String jobId) {
		schedulerService.stopTask(jobId);
		return "Job [" + jobId + "] stopped.";
	}

	@PostMapping("/stopAll")
	public String stopAllJobs() {
		schedulerService.stopAllTasks();
		return "All jobs stopped.";
	}

	@GetMapping("/list")
	public Map<String, Boolean> listJobs() {
		return schedulerService.listJobs();
	}
}
