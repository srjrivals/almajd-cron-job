package com.almajd.cron.lambda.handler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = { "com.almajd.cron.lambda", // include your service package root
		"com.almajd.cron.lambda.service" })
@EnableScheduling
public class CronJobApplication {

	private static ConfigurableApplicationContext context;

	/**
	 * Boot the Spring context for Lambda cold start & reuse during warm starts.
	 */
	public static synchronized ConfigurableApplicationContext getContext() {
		if (context == null) {
			context = new SpringApplicationBuilder(CronJobApplication.class).web(WebApplicationType.NONE).run();
		}
		return context;
	}

	/**
	 * Allow local running (e.g., `mvn spring-boot:run`) to test @Scheduled jobs.
	 */
	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(CronJobApplication.class);
		app.setWebApplicationType(WebApplicationType.NONE);
		app.run(args);
	}
}
