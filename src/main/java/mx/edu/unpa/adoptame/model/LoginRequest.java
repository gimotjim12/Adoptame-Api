package mx.edu.unpa.adoptame.model;

import lombok.Data;

@Data
public class LoginRequest {
	private String email;
	private String password;
}
