package com.almajd.cron.lambda.handler;

import java.util.Map;

import org.springframework.context.ConfigurableApplicationContext;

import com.almajd.cron.lambda.service.CronJobService;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class LambdaHandler implements RequestHandler<Map<String, Object>, String> {

	@Override
    public String handleRequest(Map<String, Object> event, Context context) {
        context.getLogger().log("LambdaHandler invoked (EventBridge cron). Bootstrapping Spring...\n");
        ConfigurableApplicationContext appContext = CronJobApplication.getContext();
        CronJobService service = appContext.getBean(CronJobService.class);
        String result = service.runOnce();
        context.getLogger().log("Job completed with result: " + result + "\n");
        return result;
    }
}