package com.almajd.cron.lambda.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Skeleton job. In Lambda, EventBridge triggers the handler which calls runOnce().
 * When running locally (java -jar or mvn spring-boot:run), the @Scheduled method
 * demonstrates cron-style triggering with the same business logic.
 */
@Service
public class CronJobService {

    @Value("${app.message:Hello from the job!}")
    private String message;

    @Value("${app.timezone:UTC}")
    private String timezone;

    private static final DateTimeFormatter TS_FMT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss")
                    .withZone(ZoneId.of("UTC"));

    public String runOnce() {
        String ts = TS_FMT.format(Instant.now());
        String out = "[CronJobService] " + ts + " | " + message;
        System.out.println(out);
        return out;
    }

    /**
     * Local-only scheduler (ignored by Lambda lifecycle). Useful for testing.
     * Cron is configurable via application.properties (app.cron).
     *
     * Default: run every 5 minutes.
     */
    @Scheduled(cron = "${app.cron:0 0/5 * * * *}")
    public void scheduledLocalRun() {
        runOnce();
    }
}
