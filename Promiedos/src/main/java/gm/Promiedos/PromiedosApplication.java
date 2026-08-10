package gm.Promiedos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PromiedosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PromiedosApplication.class, args);
	}

}
