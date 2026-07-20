package com.sts.boot.client.model.account;

public class AccountResponse {

    private Long accountNo;
    private String ifscCode;
    private String bankAddress;
    private String name;
    private String address;
    private Long aadharNo;
    private String pancardNo;
    private Integer code;
    private String description;

    public AccountResponse() {
    }

    public AccountResponse(Long accountNo, String ifscCode, String bankAddress, String name, String address, Long aadharNo, String pancardNo, Integer code, String description) {
        this.accountNo = accountNo;
        this.ifscCode = ifscCode;
        this.bankAddress = bankAddress;
        this.name = name;
        this.address = address;
        this.aadharNo = aadharNo;
        this.pancardNo = pancardNo;
        this.code = code;
        this.description = description;
    }

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBankAddress() {
        return bankAddress;
    }

    public void setBankAddress(String bankAddress) {
        this.bankAddress = bankAddress;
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
        return "AccountResponse{" +
                "accountNo=" + accountNo +
                ", ifscCode='" + ifscCode + '\'' +
                ", bankAddress='" + bankAddress + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", aadharNo=" + aadharNo +
                ", pancardNo='" + pancardNo + '\'' +
                ", code=" + code +
                ", description='" + description + '\'' +
                '}';
    }

}

