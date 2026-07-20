package com.sts.boot.client.model.employee;

public class EmployeeResponse {

    private Integer empId;
    private String emailId;
    private String name;
    private Double exp;
    private String skill;
    private Integer code;
    private String description;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Integer empId, String emailId, String name, Double exp, String skill, Integer code, String description) {
        this.empId = empId;
        this.emailId = emailId;
        this.name = name;
        this.exp = exp;
        this.skill = skill;
        this.code = code;
        this.description = description;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getExp() {
        return exp;
    }

    public void setExp(Double exp) {
        this.exp = exp;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "EmployeeResponse{" +
                "empId=" + empId +
                ", emailId='" + emailId + '\'' +
                ", name='" + name + '\'' +
                ", exp=" + exp +
                ", skill='" + skill + '\'' +
                ", code=" + code +
                ", description='" + description + '\'' +
                '}';
    }

}

