package com.cronscheduling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@SpringBootApplication
@EnableScheduling
public class CronschedulingApplication {

	public static void main(String[] args) {
		SpringApplication.run(CronschedulingApplication.class, args);
	}

}

/*if you didn't add spring web dependency this dependency contain Tomcat server then when you run the application then it run and get stopped after running*/
/*By this method without spring web dependency it can alive the application server. How it works?*/
/*@EnableScheduling tells Spring to look for @Scheduled methods

When your application starts, Spring scans all beans for @Scheduled annotations.

It creates a background task scheduler thread pool to run these methods at fixed times.

@Component registers your job as a Spring bean

Without this, Spring would never see your scheduled method.

@Scheduled(fixedRate = 5000) runs the method repeatedly every 5 seconds

After startup, Spring spawns a non-daemon thread to execute doSomething() every 5 seconds.

Non-daemon threads prevent the JVM from exiting automatically, so the process stays alive.

The application won’t stop unless you manually terminate it (or the process crashes).*/

/* Why this activates the app without a server?

Normally, a web server (Tomcat, Jetty, Netty) keeps the JVM running by listening on a port.

If there’s no server and no scheduled tasks or listeners, Spring Boot starts, does nothing, and exits immediately.

By adding a scheduled job, you’ve given the app work to do continuously, so Spring keeps it alive.*/

/*Key requirements to make it work: Annotate your main app class with @EnableScheduling & Make sure your 
scheduled job is a Spring bean (@Component, @Service, etc.) & Ensure you have at least spring-boot-starter in your dependencies (which you already do).*/

/* Also we can alive server by running this command gradlew bootRun without this method*/
//@Component
//class MyJob {
//    @Scheduled(fixedRate = 5000)
//    public void doSomething() {
//        System.out.println("Running task at " + System.currentTimeMillis());
//    }
//}