package view_thymeleaf.demobaitap_thymeleaf.model.entity;

import java.util.Date;

public class Student {
    private Integer stuId;
    private String fullName;
    private Boolean gender;
    private Date birthday;
    private String address;
    private String className;
    private Double scholarShip;

    public Student() {
    }

    public Student(Integer stuId, String fullName, Boolean gender, Date birthday, String address, String className, Double scholarShip) {
        this.stuId = stuId;
        this.fullName = fullName;
        this.gender = gender;
        this.birthday = birthday;
        this.address = address;
        this.className = className;
        this.scholarShip = scholarShip;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public Double getScholarShip() {
        return scholarShip;
    }

    public void setScholarShip(Double scholarShip) {
        this.scholarShip = scholarShip;
    }

    public Integer getStuId() {
        return stuId;
    }

    public void setStuId(Integer stuId) {
        this.stuId = stuId;
    }
}
