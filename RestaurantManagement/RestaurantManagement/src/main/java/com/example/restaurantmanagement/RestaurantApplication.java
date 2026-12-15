package com.example.restaurantmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class RestaurantApplication {

	private static ConfigurableApplicationContext context;

	public static void main(String[] args) {
		context = SpringApplication.run(RestaurantApplication.class, args);
	}

	public static void restartWithProfile(String profile) {
		Thread restartThread = new Thread(() -> {
			try {
				Thread.sleep(300);
				if (context != null) {
					context.close();
				}
				Thread.sleep(700);
				System.setProperty("spring.profiles.active", profile);
				context = SpringApplication.run(RestaurantApplication.class, "--spring.profiles.active=" + profile);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		});
		restartThread.setDaemon(false);
		restartThread.start();
	}
}