package name.dannywatts.cmpsc221_hw5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Cmpsc221Hw5Application {

	public static void main(String[] args) {
		SpringApplication.run(Cmpsc221Hw5Application.class, args);
	}

	@GetMapping("/")
	public String index() {
		return "Hello, world!";
	}

}
