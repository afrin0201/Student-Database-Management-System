package com.example.student_db_management_system.shared;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class Teacher implements Serializable {
    private String id;
    private String name;
    private String email;
    private String department;
    private String password;
    private String undergradSchool;
    private String gradSchool;
    private String researchInterest;

    // Additional profile fields
    private String phoneNumber;
    private String officeRoom;
    private String designation;
    private LocalDate joiningDate;
    private LocalDate dateOfBirth;
    private String gender;
    private String bloodGroup;
    private String nationalId;
    private String address;
    private String profilePictureUrl;
    private String personalWebsite;
    private List<String> assignedCourseIds;

    public Teacher() {}

    public Teacher(String id, String name, String email, String department, String password,
                   String undergradSchool, String gradSchool, String researchInterest,
                   String phoneNumber, String officeRoom, String designation,
                   String gender, String bloodGroup, String nationalId,
                   String address, String profilePictureUrl, String personalWebsite, List<String> assignedCourseIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.password = password;
        this.undergradSchool = undergradSchool;
        this.gradSchool = gradSchool;
        this.researchInterest = researchInterest;

        this.phoneNumber = phoneNumber;
        this.officeRoom = officeRoom;
        this.designation = designation;
        this.joiningDate = LocalDate.of(2000,1,1);
        this.dateOfBirth = LocalDate.of(2000,1,1);
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.nationalId = nationalId;
        this.address = address;
        this.profilePictureUrl = profilePictureUrl;
        this.personalWebsite = personalWebsite;
        this.assignedCourseIds=assignedCourseIds;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public String getPassword() { return password; }
    public String getUndergradSchool() { return undergradSchool; }
    public String getGradSchool() { return gradSchool; }
    public String getResearchInterest() { return researchInterest; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getOfficeRoom() { return officeRoom; }
    public String getDesignation() { return designation; }
    public LocalDate  getJoiningDate() { return joiningDate; }
    public LocalDate  getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getBloodGroup() { return bloodGroup; }
    public String getNationalId() { return nationalId; }
    public String getAddress() { return address; }
    public String getProfilePictureUrl() { return profilePictureUrl; }
    public String getPersonalWebsite() { return personalWebsite; }
    public List getAssignedCourseIds(){
        return assignedCourseIds;
    }
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }
    public void setPassword(String password) { this.password = password; }
    public void setUndergradSchool(String undergradSchool) { this.undergradSchool = undergradSchool; }
    public void setGradSchool(String gradSchool) { this.gradSchool = gradSchool; }
    public void setResearchInterest(String researchInterest) { this.researchInterest = researchInterest; }

    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setOfficeRoom(String officeRoom) { this.officeRoom = officeRoom; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public void setGender(String gender) { this.gender = gender; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }
    public void setAddress(String address) { this.address = address; }
    public void setProfilePictureUrl(String profilePictureUrl) { this.profilePictureUrl = profilePictureUrl; }
    public void setPersonalWebsite(String personalWebsite) { this.personalWebsite = personalWebsite; }

    public void setAssignedCourseIds(List<String> assignedCourseIds) {
        this.assignedCourseIds = assignedCourseIds;
    }
}