
//(Abstraction/Single Resposibility): Handles input validation rules seperately from UI

public class InternValidator {
public static String validate(String name, String email) {
if (name== null || name.trim().isEmpty()) {
return "Full Name is required.";
}
if (email == nulll || !email.contains("@") || !email.contains(" . ")) {
return "Please enter a valid Email address.";
}
return null;  //null means valid
}
} 
