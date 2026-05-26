package us.demeulder.demoqueue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class DemoqueueApplication {

	private static final Logger logger = LoggerFactory.getLogger(DemoqueueApplication.class);

	public static void main(String[] args) {
		logger.info("Starting application...");
		SpringApplication.run(DemoqueueApplication.class, args);
	}

}
