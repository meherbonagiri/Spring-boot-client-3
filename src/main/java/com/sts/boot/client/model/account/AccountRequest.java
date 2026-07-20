package com.sts.boot.client.model.account;

public class AccountRequest {

    private String name;
    private String address;
    private Long aadharNo;
    private String pancardNo;

    public AccountRequest() {
    }

    public AccountRequest(String name, String address, Long aadharNo, String pancardNo) {
        this.name = name;
        this.address = address;
        this.aadharNo = aadharNo;
        this.pancardNo = pancardNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getAadharNo() {
        return aadharNo;
    }

    public void setAadharNo(Long aadharNo) {
        this.aadharNo = aadharNo;
    }

    public String getPancardNo() {
        return pancardNo;
    }

    public void setPancardNo(String pancardNo) {
        this.pancardNo = pancardNo;
    }

    @Override
    public String toString() {
        return "AccountRequest{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", aadharNo=" + aadharNo +
                ", pancardNo='" + pancardNo + '\'' +
                '}';
    }

}

