package practice_DAO_pattern;

public class StudentManagement {
 private Integer sid;
 private String name;
private Integer standard;
private  String email;
public Integer getSid() {
	return sid;
}
public void setSid(Integer sid) {
	this.sid = sid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Integer getStandard() {
	return standard;
}
public void setStandard(Integer standard) {
	this.standard = standard;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
@Override
public String toString() {
	return "StudentManagement [sid=" + sid + ", name=" + name + ", standard=" + standard + ", email=" + email + "]";
}

}
