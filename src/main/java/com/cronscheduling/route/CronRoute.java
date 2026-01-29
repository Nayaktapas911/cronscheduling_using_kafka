package com.cronscheduling.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class CronRoute extends RouteBuilder {

	@Override
	public void configure() throws Exception {
		// Trigger every day at 10:15 AM using cron
		from("quartz://myTimer?cron=0/10+*+*+*+*+?").routeId("cronKafkaRoute")//quartz://Means you're using Camel’s Quartz component (a scheduler). myTimer — A logical name for the Quartz job. Think of it as a unique ID inside Camel to keep track of the job. You could name it anything.
				.log("Cron triggered - sending message to Kafka")
				.setBody(simple("Triggered message at ${date:now:yyyy-MM-dd HH:mm:ss}"))
				.to("kafka:{{kafka.topic}}?brokers={{camel.component.kafka.brokers}}");
	}

}
