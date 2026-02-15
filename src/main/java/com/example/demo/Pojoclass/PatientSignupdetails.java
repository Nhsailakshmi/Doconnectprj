package com.example.demo.Pojoclass;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.websocket.OnMessage;
import lombok.Data;

@Data
public class PatientSignupdetails {

private int id;
private String firstName;
@NotNull
private String lastName;
@NotNull
private String phoneNumber;
@NotNull
private String emailId;
@NotNull
private String passWord;
	
	
	
}
