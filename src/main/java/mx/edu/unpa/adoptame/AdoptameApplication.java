package mx.edu.unpa.adoptame;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"mx.edu.unpa.adoptame", "mx.edu.unpa.config"})
public class AdoptameApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdoptameApplication.class, args);
	}

}
