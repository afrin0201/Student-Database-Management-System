package com.example.student_db_management_system.shared;
import java.util.List;
public class Course {
    private String code;
    private String title;
    private Teacher assignedTeacher;
    private List<String> prerequisite;
    public String getCode(){return code;}
    public void setCode(String code){this.code=code;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public Teacher getAssignedTeacher(){return assignedTeacher;}
    public void setAssignedTeacher(Teacher assignedTeacher){this.assignedTeacher=assignedTeacher;}
    public List<String> getPrerequisite(){return prerequisite;}
    public void setPrerequisite(List<String> prerequisite){this.prerequisite=prerequisite;}
}
