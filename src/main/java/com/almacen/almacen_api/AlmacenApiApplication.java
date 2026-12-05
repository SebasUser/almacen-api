package com.almacen.almacen_api;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AlmacenApiApplication {

	public static void main(String[] args) {
		// Todas las fechas del sistema son hora de Lima, sin importar la zona del servidor (en la nube es UTC)
		TimeZone.setDefault(TimeZone.getTimeZone("America/Lima"));
		SpringApplication.run(AlmacenApiApplication.class, args);
	}

}





