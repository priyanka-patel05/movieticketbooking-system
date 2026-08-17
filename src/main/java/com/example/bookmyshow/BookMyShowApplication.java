package com.example.bookmyshow;

import com.example.bookmyshow.controller.UserController;
import com.example.bookmyshow.dto.SignUpRequestDTO;
import com.example.bookmyshow.dto.SignUpResponseDTO;
import com.example.bookmyshow.models.BaseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BookMyShowApplication {



	public static void main(String[] args) {
		SpringApplication.run(BookMyShowApplication.class, args);
	}

}

