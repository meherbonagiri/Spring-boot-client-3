package com.sts.boot.client.model.employee;

public class EmployeeUpdateRequest {

    private Integer empId;
    private String name;
    private Double exp;
    private String skill;

    public EmployeeUpdateRequest() {
    }

    public EmployeeUpdateRequest(Integer empId, String name, Double exp, String skill) {
        this.empId = empId;
        this.name = name;
        this.exp = exp;
        this.skill = skill;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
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

    @Override
    public String toString() {
        return "EmployeeUpdateRequest{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", exp=" + exp +
                ", skill='" + skill + '\'' +
                '}';
    }

}

