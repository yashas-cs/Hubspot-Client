package com.hubspot.api.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public class ContactProperties extends GenericJson {

    @Key
    private String firstname;

    @Key
    private String lastname;

    @Key
    private String email;

    @Key
    private String phone;

    @Key
    private String company;

    @Key
    private String jobtitle;

    public ContactProperties() {
    }

    public ContactProperties(String firstname, String lastname, String email) {
        this.firstname = firstname;
        this.lastname  = lastname;
        this.email     = email;
    }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getJobtitle() { return jobtitle; }
    public void setJobtitle(String jobtitle) { this.jobtitle = jobtitle; }

    @Override
    public String toString() {
        return "ContactProperties{" +
                "firstname='" + firstname + '\'' +
                ", lastname='"  + lastname  + '\'' +
                ", email='"     + email     + '\'' +
                ", phone='"     + phone     + '\'' +
                ", company='"   + company   + '\'' +
                ", jobtitle='"  + jobtitle  + '\'' +
                '}';
    }
}
