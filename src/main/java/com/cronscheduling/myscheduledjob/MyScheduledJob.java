package com.cronscheduling.myscheduledjob;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MyScheduledJob {

	// Run every 5 seconds (fixed rate)
	@Scheduled(fixedRate = 5000)
	public void runAtFixedRate() {
		System.out.println("Fixed rate task: " + System.currentTimeMillis());
	}

	// Run every 10 seconds, but wait for previous execution to finish
	@Scheduled(fixedDelay = 10000)
	public void runWithFixedDelay() {
		System.out.println("Fixed delay task: " + System.currentTimeMillis());
	}

	// Run every day at 2:30 AM (cron expression: second minute hour day month weekday)
	@Scheduled(cron = "0 30 2 * * *", zone = "Asia/Kolkata")
	public void runUsingCron() {
		System.out.println("Cron job executed at 2:30 AM");
	}

}
