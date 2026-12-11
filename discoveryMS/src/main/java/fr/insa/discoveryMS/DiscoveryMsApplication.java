package fr.insa.discoveryMS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableEurekaServer
public class DiscoveryMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscoveryMsApplication.class, args);
	}

}
