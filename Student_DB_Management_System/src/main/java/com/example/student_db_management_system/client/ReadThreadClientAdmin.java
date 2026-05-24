package com.example.student_db_management_system.client;

import com.example.student_db_management_system.shared.*;
import javafx.application.Platform;

import java.util.function.Consumer;

public class ReadThreadClientAdmin implements Runnable {
    private final AdminClient client;
    private final Thread thr;
    private LoginResponseListenerAdmin loginListener;

    private Consumer<String> studentAddResponseListener;
    private Consumer<String> teacherAddResponseListener;

    private Consumer<String> teacherDeleteResponseListener;
    private Consumer<String> studentDeleteResponseListener;

    // private Consumer<Student> studentSearchResponseListener; // commented out as per your code
    private Consumer<String> assignCourseResponseListener;

    private Consumer<TeacherListResponse> teacherListResponseListener;

    public ReadThreadClientAdmin(AdminClient client) {
        this.client = client;
        this.thr = new Thread(this, "Read Thread Client Admin");
        thr.start();
    }

    public void setLoginResponseListener(LoginResponseListenerAdmin listener) {
        this.loginListener = listener;
    }

    public void setStudentAddResponseListener(Consumer<String> listener) {
        this.studentAddResponseListener = listener;
    }

    public void setTeacherAddResponseListener(Consumer<String> listener) {
        this.teacherAddResponseListener = listener;
    }

    public void setTeacherDeleteResponseListener(Consumer<String> listener) {
        this.teacherDeleteResponseListener = listener;
    }

    public void setStudentDeleteResponseListener(Consumer<String> listener) {
        this.studentDeleteResponseListener = listener;
    }

//    public void setStudentSearchResponseListener(Consumer<Student> listener) {
//        this.studentSearchResponseListener = listener;
//    }

    public void setAssignCourseResponseListener(Consumer<String> listener) {
        this.assignCourseResponseListener = listener;
    }

    public void setTeacherListResponseListener(Consumer<TeacherListResponse> listener) {
        this.teacherListResponseListener = listener;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Object obj = client.networkUtil.read();

                if (obj instanceof Admin a) {
                    client.admin = a;
                    if (loginListener != null) {
                        Platform.runLater(() -> loginListener.onLoginResponse(a));
                    }
                }
                else if (obj instanceof String response) {
                    if (response.startsWith("teacher-add-response:") && teacherAddResponseListener != null) {
                        String res = response.replace("teacher-add-response:", "");
                        Platform.runLater(() -> teacherAddResponseListener.accept(res));
                    }
                    else if (response.startsWith("student-add-response:") && studentAddResponseListener != null) {
                        String res = response.replace("student-add-response:", "");
                        Platform.runLater(() -> studentAddResponseListener.accept(res));
                    }
                    else if (response.startsWith("teacher-delete-response:") && teacherDeleteResponseListener != null) {
                        String res = response.replace("teacher-delete-response:", "");
                        Platform.runLater(() -> teacherDeleteResponseListener.accept(res));
                    }
                    else if (response.startsWith("student-delete-response:") && studentDeleteResponseListener != null) {
                        String res = response.replace("student-delete-response:", "");
                        Platform.runLater(() -> studentDeleteResponseListener.accept(res));
                    }
                    else if (response.startsWith("assign-course-response:") && assignCourseResponseListener != null) {
                        String msg = response.replace("assign-course-response:", "");
                        Platform.runLater(() -> assignCourseResponseListener.accept(msg));
                    }
                }
                else if (obj instanceof TeacherListResponse response) {
                    if (teacherListResponseListener != null) {
                        Platform.runLater(() -> teacherListResponseListener.accept(response));
                    }
                }
                else if (obj == null) {
                    client.admin = null;
                    if (loginListener != null) {
                        Platform.runLater(() -> loginListener.onLoginResponse(null));
                    }
                }
                else {
                    // Optional: log unknown object type
                    System.out.println("Received unknown object: " + obj.getClass());
                }
            } catch (Exception e) {
                e.printStackTrace();
                break;  // stop on error to avoid infinite errors
            }
        }
    }
}
