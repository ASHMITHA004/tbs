package com.project.Train_Booking_System.dto.response;

public class LoginResponseDto {
	private String token;
    private String tokenType;
    private String name;
    private String email;

    public LoginResponseDto(String token, String name, String email) {
        this.token = token;
        this.tokenType = "Bearer";
        this.name = name;
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

}
