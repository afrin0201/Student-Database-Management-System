package com.example.student_db_management_system.client;

import com.example.student_db_management_system.shared.Student;

public class ReadThreadClient implements Runnable {
    private final StudentClient client;
    private final Thread thr;

    private LoginResponseListener loginListener;

    public ReadThreadClient(StudentClient client) {
        this.client = client;
        this.thr = new Thread(this, "Read Thread Client");
        thr.start();
    }

    public void setLoginResponseListener(LoginResponseListener listener) {
        this.loginListener = listener;
    }

    public void run() {
        while (true) {
            try {
                Object obj = client.networkUtil.read();
                if (obj instanceof Student s) {
                    client.student = s;
                    if (loginListener != null) {
                        loginListener.onLoginResponse(s);
                    }
                } else if (obj == null) {
                    client.student = null;
                    if (loginListener != null) {
                        loginListener.onLoginResponse(null);
                    }
                }
                // Handle other message types here if needed
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
