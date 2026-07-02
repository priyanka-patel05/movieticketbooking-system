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
public class BookMyShowApplication implements CommandLineRunner {
	@Autowired
	UserController userController;

	@Override
	public void run(String... args) throws Exception {
		SignUpRequestDTO requestDTO = new SignUpRequestDTO();
		requestDTO.setEmail("Hari@gmail.com");
		requestDTO.setPassword("12345");

		SignUpResponseDTO responseDTO = userController.SignUp(requestDTO);
		System.out.println(responseDTO.getMessage());
	}



		public static void main(String[] args) {
			SpringApplication.run(BookMyShowApplication.class, args);
		}

	}

