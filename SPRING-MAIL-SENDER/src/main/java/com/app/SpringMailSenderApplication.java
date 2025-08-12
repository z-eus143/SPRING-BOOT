package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.app.service.EmailService;

import jakarta.mail.MessagingException;

@SpringBootApplication
public class SpringMailSenderApplication {

	public static void main(String[] args) throws MessagingException {
		ConfigurableApplicationContext run = SpringApplication.run(SpringMailSenderApplication.class, args);

		EmailService service = run.getBean(EmailService.class);

		String toEmail = "tmaji112@gmail.com";
		String subject = "Registeration to Demo App";
//		String body = "Hi Dear Tanmay, " + " Thank you for registering to our app"
//				+ " we would like you to explore the services we provide throug app" + " contact : 7219293995"
//				+ " email : tmaji435@gmail.com" + " note : don't reply to this email";

//		service.sendMail(toEmail, subject, body);

		service.sendMailWithTemplate(toEmail, subject, "Tanmay Maji");
	}

}
