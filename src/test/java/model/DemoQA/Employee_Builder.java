package model.DemoQA;

public class Employee_Builder {
  private final String firstName;
  private final String lastName;
  private final String age;
  private final String email;
  private final String salary;
  private final String department;

  // Private constructor to enforce object creation via the Builder
  private Employee_Builder(Builder builder) {
    this.firstName = builder.firstName;
    this.lastName = builder.lastName;
    this.age = builder.age;
    this.email = builder.email;
    this.salary = builder.salary;
    this.department = builder.department;
  }

  // Getters
  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getAge() {
    return age;
  }

  public String getEmail() {
    return email;
  }

  public String getSalary() {
    return salary;
  }

  public String getDepartment() {
    return department;
  }

  // Static Builder Class
  public static class Builder {
    private String firstName;
    private String lastName;
    private String age;
    private String email;
    private String salary;
    private String department;

    public Builder setFirstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public Builder setLastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public Builder setAge(String age) {
      this.age = age;
      return this;
    }

    public Builder setEmail(String email) {
      this.email = email;
      return this;
    }

    public Builder setSalary(String salary) {
      this.salary = salary;
      return this;
    }

    public Builder setDepartment(String department) {
      this.department = department;
      return this;
    }

    public Employee_Builder build() {
      return new Employee_Builder(this);
    }
  }
}
