package com.sts.boot.client.model.employee;

public class EmployeeRequest {

    private String name;
    private Double exp;
    private String skill;

    public EmployeeRequest() {
    }

    public EmployeeRequest(String name, Double exp, String skill) {
        this.name = name;
        this.exp = exp;
        this.skill = skill;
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
        return "EmployeeRequest{" +
                "name='" + name + '\'' +
                ", exp=" + exp +
                ", skill='" + skill + '\'' +
                '}';
    }

}

