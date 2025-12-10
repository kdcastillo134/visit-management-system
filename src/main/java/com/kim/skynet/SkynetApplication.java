package com.kim.skynet;

import jakarta.annotation.PostConstruct;
import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SkynetApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkynetApplication.class, args);
	}

        @PostConstruct
        public void init() {
            TimeZone.setDefault(TimeZone.getTimeZone("America/Guatemala"));
        }
}
