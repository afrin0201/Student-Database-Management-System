package com.example.student_db_management_system.client;

import com.example.student_db_management_system.shared.Teacher;

public class ReadThreadClientTeacher implements Runnable {
    private final TeacherClient client;
    private final Thread thr;

    private LoginResponseListenerTeacher loginListener;

    public ReadThreadClientTeacher(TeacherClient client) {
        this.client = client;
        this.thr = new Thread(this, "Read Thread Client Teacher");
        thr.start();
    }

    public void setLoginResponseListener(LoginResponseListenerTeacher listener) {
        this.loginListener = listener;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Object obj = client.networkUtil.read();

                if (obj instanceof Teacher t) {
                    client.teacher = t;
                    if (loginListener != null) {
                        loginListener.onLoginResponse(t);
                    }
                } else if (obj == null) {
                    client.teacher = null;
                    if (loginListener != null) {
                        loginListener.onLoginResponse(null);
                    }
                }

                // Add more message type handlers if needed

            } catch (Exception e) {
                e.printStackTrace();
                break; // Optional: break to stop thread after fatal error
            }
        }
    }
}
