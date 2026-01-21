package com.model; // Fixed: Must match your folder structure "com.model"

public class Student {
    // 1. Private fields (matching your database columns)
    private int sid;
    private String sname;
    private String sdept;

    // 2. Default Constructor (Required for many frameworks/JSP)
    public Student() {
        super();
    }

    // 3. Parameterized Constructor
    public Student(int sid, String sname, String sdept) {
        super();
        this.sid = sid;
        this.sname = sname;
        this.sdept = sdept;
    }

    // 4. Getters and Setters (Fixed to match "sid", "sname", "sdept")
    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSdept() {
        return sdept;
    }

    public void setSdept(String sdept) {
        this.sdept = sdept;
    }
}