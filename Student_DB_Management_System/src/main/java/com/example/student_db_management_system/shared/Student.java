package com.example.student_db_management_system.shared;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username, password, name, email, presentAddress, permanentAddress, hall, session;
    private int studentId, level, term;
    private String department;
    private List<String> completedCourses, currentCourses, registeredForEnrollment;
    private LocalDate dateOfBirth;
    private String phoneNumber, bankAccountNo, nid;
    private String adviser;
    private boolean isResident;
    private String image;
    double paymentOfDinning,paymentOfHall,paymentOfTuition;
    double totalBalance;

    private Map<String,String> result;

    // Default constructor
    public Student() {
        completedCourses = new ArrayList<>();
        currentCourses = new ArrayList<>();
        registeredForEnrollment=new ArrayList<>();
        result=new HashMap<String,String>();
    }


    // Parameterized constructor
    public Student(String username, String password, String name, int level, int term,
                   String session, String adviser, String hall, boolean isResident) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.level = level;
        this.term = term;
        this.department = "Computer Science And Engineering";
        this.adviser = adviser;
        this.hall = hall;
        this.isResident = isResident;
        completedCourses = new ArrayList<>();
        currentCourses = new ArrayList<>();
        registeredForEnrollment=new ArrayList<>();
        result=new HashMap<String,String>();
        dateOfBirth=LocalDate.of(2000,1,1);
        this.session=session;
    }
    //username,password,name,studentId,level,term,department,session,email,dateOfBirth,phoneNumber,bankAccountNo,nid,hall,isResident,presentAddress,permanentAddress,completedCourses,currentCourses,registeredForEnrollment,adviser,image,result
    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getTerm() { return term; }
    public void setTerm(int term) { this.term = term; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<String> getCompletedCourses() { return completedCourses; }
    public void setCompletedCourses(List<String>completedCourses) {this.completedCourses=completedCourses;}

    public List<String> getCurrentCourses() { return currentCourses; }
    public void setCurrentCourses(List<String>currentCourses) {this.currentCourses=currentCourses;}

    public List<String> getRegisteredForEnrollment() { return registeredForEnrollment; }
    public void setRegisteredForEnrollment(List<String>registeredForEnrollment) {this.registeredForEnrollment=registeredForEnrollment;}

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getBankAccountNo() { return bankAccountNo; }
    public void setBankAccountNo(String bankAccountNo) { this.bankAccountNo = bankAccountNo; }

    public String getPresentAddress() { return presentAddress; }
    public void setPresentAddress(String presentAddress) { this.presentAddress = presentAddress; }

    public String getPermanentAddress() { return permanentAddress; }
    public void setPermanentAddress(String permanentAddress) { this.permanentAddress = permanentAddress; }

    public String getHall() { return hall; }
    public void setHall(String hall) { this.hall = hall; }

    public boolean isResident() { return isResident; }
    public void setResident(boolean resident) { isResident = resident; }

    public String getNid() { return nid; }
    public void setNid(String nid) { this.nid = nid; }

    public String getAdviser() { return adviser; }
    public void setAdviser(String adviser) { this.adviser = adviser; }

    public String getSession() { return session; }
    public void setSession(String session) { this.session = session; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Map<String,String> getResult() {return result;}
    public void setResult(Map<String,String>result) {this.result=result;}

    public double getPaymentOfDinning() {return paymentOfDinning;}
    public void setPaymentOfDinning(double paymentOfDinning) {this.paymentOfDinning=paymentOfDinning;}

    public double getPaymentOfHall() {return paymentOfHall;}
    public void setPaymentOfHall(double paymentOfHall) {this.paymentOfHall=paymentOfHall;}

    public double getPaymentOfTuition() {return paymentOfTuition;}
    public void setPaymentOfTuition(double paymentOfTuition) {this.paymentOfTuition=paymentOfTuition;}

    public double getTotalBalance() {return totalBalance;}
    public void setTotalBalance(double totalBalance) {this.totalBalance=totalBalance;}

}

// username,password,name,studentId,level,term,department,session,email,dateOfBirth,phoneNumber,bankAccountNo,nid,hall,isResident,presentAddress,permanentAddress,completedCourses,currentCourses,registeredForEnrollment,adviser,image,result

/*
BUET CSE Curriculum (Core Courses by Term)

gradeL1T1={4.0,3.75,3.5,4.0}

Level‑1 Term‑1 (L1T1)
CSE101 Structured Programming, CSE102 Sessional
CSE103 Discrete Mathematics, CSE109 Programming, CSE110 Programming Sessional
EEE163 Intro Electrical Engg, EEE164 Sessional
MATH141 Calculus‑I, PHY129 Physics, PHY114 Physics Sessional

Level‑1 Term‑2 (L1T2)
CSE105 Data Structures & Algorithms‑I, CSE106 Sessional
CSE107 OOP, CSE108 OOP Sessional
MATH143 Linear Algebra, ME165 Basic Mech Engg
ME174 Mech Engg Drawing & CAD, CHEM113 Chemistry, CHEM118 Chemistry Sessional

Level‑2 Term‑1 (L2T1)
CSE203 DSA‑I, CSE204 Sessional, CSE205 Digital Logic, CSE206 Sessional
CSE207 DSA‑II, CSE208 Sessional, CSE215 Database, CSE216 Sessional
CSE218 Numerical Methods, CSE219 Signals & Systems, CSE220 Sessional

Level‑2 Term‑2 (L2T2)
CSE209 Computer Architecture, CSE210 Sessional
CSE211 Theory of Computation, CSE213 Software Engg, CSE214 Sessional
CSE273 Materials Modeling, CSE274 Sessional

Level‑3 Term‑1 (L3T1)
CSE300 Technical Writing, CSE301 Math Analysis
CSE305 Computer Architecture, CSE306 Sessional, CSE307 Software Engg, CSE308 Sessional
CSE309 Compiler Theory, CSE310 Sessional, CSE311 Data Comm
CSE313 Operating Systems, CSE314 Sessional, CSE315 Microprocessors, CSE316 Sessional
CSE317 Artificial Intelligence, CSE318 Sessional

Level‑3 Term‑2 (L3T2)
CSE321 Computer Networks, CSE322 Sessional
CSE325 Info System Design, CSE326 Sessional
CSE329 Machine Learning, CSE330 Sessional
CSE391 Embedded Systems, CSE392 Sessional

Level‑4 Term‑1 (L4T1)
CSE400 Project & Thesis
CSE405 Computer Security, CSE406 Sessional
CSE409 Computer Graphics, CSE410 Sessional
CSE411 Simulation & Modeling, CSE412 Sessional
CSE413 High Performance Computing
*/

