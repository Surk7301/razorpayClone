package com.suraj.razorpay;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RazorpayApplication {

	public static void main(String[] args) {

		Dotenv dotenv = Dotenv.configure()
				.ignoreIfMalformed()
				.ignoreIfMissing()
				.load();

		dotenv.entries()
				.forEach(entry ->
						System.setProperty(entry.getKey(), entry.getValue()));

		SpringApplication.run(RazorpayApplication.class, args);
	}
}