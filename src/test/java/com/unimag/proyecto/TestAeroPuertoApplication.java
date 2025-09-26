package com.unimag.proyecto;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;

public class TestAeroPuertoApplication {

	public static void main(String[] args) {
		SpringApplication.from(TestAeroPuertoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
