package entity;

public class User {

    int UserID;
    String Name;
    String Email;
    String Phone;

    public User(int userID, String name, String email, String phone) {
        UserID = userID;
        Name = name;
        Email = email;
        Phone = phone;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        UserID = userID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }
}
