//package com.cronscheduling.config;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.SchedulingConfigurer;
//import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
//import org.springframework.scheduling.config.ScheduledTaskRegistrar;
//
///*By default, Spring runs scheduled tasks sequentially in a single thread. If you want parallel execution:*/
//@Configuration
//@EnableScheduling
//public class SchedulerConfig implements SchedulingConfigurer {
//
//	@Override
//	public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
//		ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
//		scheduler.setPoolSize(5); // Up to 5 scheduled tasks/threads can run in parallel.
//		scheduler.setThreadNamePrefix("cron-scheduler-");// give a name to the scheduled thread
//		scheduler.initialize();// initialize() → Starts the scheduler and prepares the worker threads.
//		taskRegistrar.setTaskScheduler(scheduler);// This tells Spring: “Use my scheduler (with 5 threads), not the default single-thread scheduler.”
//	}
//
//}
