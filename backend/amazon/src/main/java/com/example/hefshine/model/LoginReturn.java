package com.example.hefshine.model;

//import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter@Setter@NoArgsConstructor
public class LoginReturn {
	
	
	
public LoginReturn(int id, int accountType, String errorMessage) {
		super();
		this.id = id;
		this.accountType = accountType;
		this.errorMessage = errorMessage;
	}
int id;
int accountType;
String errorMessage;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getAccountType() {
	return accountType;
}
public void setAccountType(int accountType) {
	this.accountType = accountType;
}
public String getErrorMessage() {
	return errorMessage;
}
public void setErrorMessage(String errorMessage) {
	this.errorMessage = errorMessage;
}
@Override
public String toString() {
	return "LoginReturn [id=" + id + ", accountType=" + accountType + ", errorMessage=" + errorMessage + "]";
}

}
