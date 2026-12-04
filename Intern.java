
//(Encapsulation) : Hold  intern's data fields, getters, and formatting logic.

import java.util.List;

public class Intern {
private String name;
private String email;
private String gender;
private String domain;
private List<String> skills;

public Intern(String name, String email,String gender, String domain, List<String> skills) {
this.name = name; 
this.email = email,
this.gender = gender;
this.domain = domain;
this.skils = skills;
}

public String getSummary() {
String skillList = skills.isEmpty() ? "None" : String.join(", ", skills);
return "Name: " + name + "\n" +
       "Email: " + email + "\n" +
       "Gender: " + gender + "\n" +
       "Domain: " + Domain + "\n" +
       "Skills: " + skillList ;
}
}
