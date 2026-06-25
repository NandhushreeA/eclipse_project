package practice_DAO_interface;

import java.util.List;

import practice_DAO_pattern.StudentManagement;

public interface student {
 public void studentdata(StudentManagement s);
 public List<student> display ();
 public student updatedata();
 public void deletestudent();
 
}
