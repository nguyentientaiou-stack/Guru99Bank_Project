package model;

public class Customer {

  private String customerName;
  private String gender;
  private String dob;
  private String address;
  private String city;
  private String state;
  private String pin;
  private String telephone;
  private String email;
  private String password;

  public Customer(String customerName, String gender, String dob, String address, String city, String state, String pin, String telephone, String email, String password) {
    this.customerName = customerName;
    this.gender = gender;
    this.dob = dob;
    this.address = address;
    this.city = city;
    this.state = state;
    this.pin = pin;
    this.telephone = telephone;
    this.email = email;
    this.password = password;
  }

  public String getCustomerName() {
    return customerName;
  }

  public String getGender() {
    return gender;
  }

  public String getDob() {
    return dob;
  }

  public String getAddress() {
    return address;
  }

  public String getCity() {
    return city;
  }

  public String getState() {
    return state;
  }

  public String getPin() {
    return pin;
  }

  public String getTelephone() {
    return telephone;
  }

  public String getEmail() {
    return email;
  }

  public String getPassword() {
    return password;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public void setDob(String dob) {
    this.dob = dob;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public void setState(String state) {
    this.state = state;
  }

  public void setPin(String pin) {
    this.pin = pin;
  }

  public void setTelephone(String telephone) {
    this.telephone = telephone;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
