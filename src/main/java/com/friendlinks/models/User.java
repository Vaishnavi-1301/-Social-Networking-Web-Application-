package main.java.com.friendlinks.models;

public class User {

    Integer id;
    String firstName;
    String lastName;
    String email;
    String dob;
    String gender;
    String password;

    public User() {
    }

    public User(Integer id, String firstName, String lastName, String email, String dob, String gender) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dob = dob;
        this.gender = gender;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDob() {
        return this.dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return this.gender;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword()
    {
        return this.password;
    }

    @Override
    public String toString()
    {
        return "{" +
                " id="+id+"," +
                " first name= "+firstName+"," +
                " last name= "+lastName+"," +
                " email="+email+"," +
                " dob="+dob+"," +
                " gender="+gender+"," +
                " password="+password+
                "}";
    }
}
