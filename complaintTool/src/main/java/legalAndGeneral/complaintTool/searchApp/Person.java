package legalAndGeneral.complaintTool.searchApp;

public class Person {
    private String name;
    private String complaintNum;
    private String phoneNumber;
    private String address;
    private String email;

    // Constructors

    public Person() {
        // Default constructor
    }

    public Person(String name, String complaintNum, String phoneNumber, String address, String email) {
        this.name = name;
        this.complaintNum = complaintNum;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.email = email;
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getComplaintNum() {
        return complaintNum;
    }

    public void setComplaintNum(String name) {
        this.complaintNum = complaintNum;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}