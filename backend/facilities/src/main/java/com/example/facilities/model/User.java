package com.example.facilities.model;
import jakarta.persistence.*;  
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor



public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@NotBlank(message = "Username is required")
	@Size(min = 3 , max = 50 , message="Username must be between 3 and 50 characters")
	@Column(unique = true)
	private String username;

	
	@NotBlank(message = "Password is required")
	@Size(min = 6 ,  message="Password must be atleast 6 characters")
	
	private String password;
	
	@NotBlank(message = "Role is required")
	@Column(nullable = false)
	private String role;
	@Size (max = 15, message = "contact number cannot exceed 15 characters")
	private String contactNumber;
	
}
