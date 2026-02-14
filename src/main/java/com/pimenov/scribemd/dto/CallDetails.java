package com.pimenov.scribemd.dto;

public class CallDetails {

    //1  - specify a dto
    private String intent;
    private String name;
    private String dob;
    private String phone;
    private String summary;
    private String urgency;

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public String getIntent() {
        return intent;
    }

    public String getName() {
        return name;
    }

    public String getDob() {
        return dob;
    }

    public String getPhone() {
        return phone;
    }

    public String getSummary() {
        return summary;
    }

    public String getUrgency() {
        return urgency;
    }
}
