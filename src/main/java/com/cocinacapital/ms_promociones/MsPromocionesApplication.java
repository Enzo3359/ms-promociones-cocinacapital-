package com.cocinacapital.ms_promociones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class MsPromocionesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsPromocionesApplication.class, args);
	}

}
