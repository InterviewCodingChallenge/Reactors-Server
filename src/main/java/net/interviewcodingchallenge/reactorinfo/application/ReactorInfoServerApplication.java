package net.interviewcodingchallenge.reactorinfo.application;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@ComponentScan("net.interviewcodingchallenge.reactorinfo")
@EntityScan("net.interviewcodingchallenge.reactorinfo.model")
@EnableJpaRepositories("net.interviewcodingchallenge.reactorinfo.repository")
public class ReactorInfoServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReactorInfoServerApplication.class, args);
	}
	

}
