package main.java.com.friendlinks.models;

public class AuthenticUser {

    String username;
    String password;

    public AuthenticUser(){

    }

    public AuthenticUser(String username, String password)
    {
        this.username = username;
        this.password = password;
    }

    public String getUserName()
    {
        return this.username;
    }

    public void setUserName(String username)
    {
         this.username = username;
    }

    public String getPassword()
    {
        return this.password;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }

    @Override
    public String toString()
    {
        return "{"+ "username="+username+ "password="+password+
        " password="+password+
        "}";
    }

}
